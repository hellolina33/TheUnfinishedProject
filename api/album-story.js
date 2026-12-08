// Album de groupe (album-de-groupe.vercel.app): writes the trip story with the same Gemini key as the other days.
// Only the album's own server function may call it: it sends ALBUM_STORY_SECRET in a header, which never reaches a browser.
// The prompt is fixed here, so this cannot be used as a general chatbot. The text it receives is already
// pseudonymised (P1, P2…) and holds no photos, videos or voice notes. Nothing is stored.
const crypto = require("crypto");

const MODEL = process.env.GEMINI_MODEL || "gemini-3.5-flash-lite";
const MAX_INPUT = 60000;
const MAX_OUTPUT = 6000;
const DAILY_CAP = parseInt(process.env.ALBUM_DAILY_CAP || "300", 10);
let day = "", dayCount = 0;

const SYSTEM = `Tu es l'auteur d'un album photo de vacances entre amis. On te donne la discussion WhatsApp du groupe, découpée en jours et en moments.
Les prénoms sont remplacés par P1, P2… : garde exactement ces codes, n'invente aucun prénom. [photo], [vidéo], [vocal] marquent les médias envoyés.
Écris en français, ton chaleureux, drôle quand la discussion l'est, jamais mièvre. Phrases courtes. Pas d'emoji. N'invente aucun fait absent de la discussion.
Réponds UNIQUEMENT avec un objet JSON valide, sans texte autour :
{"title":"titre de l'album, 2 à 6 mots","summary":"le voyage en 2 ou 3 phrases","days":[{"day":1,"title":"titre du jour, 2 à 5 mots","story":"2 ou 3 phrases sur ce jour"}],"moments":{"<clé du moment>":"titre du moment, 2 à 5 mots"}}
Un titre pour chaque moment listé, avec sa clé exacte.`;

function same(a, b) {
  const x = Buffer.from(String(a)), y = Buffer.from(String(b));
  return x.length === y.length && crypto.timingSafeEqual(x, y);
}
function body(req) {
  if (req.body && typeof req.body === "object") return req.body;
  try { return JSON.parse(req.body || "{}"); } catch (e) { return {}; }
}

module.exports = async (req, res) => {
  res.setHeader("Cache-Control", "no-store");
  const secret = process.env.ALBUM_STORY_SECRET || "";
  if (!secret || !process.env.GEMINI_API_KEY) return res.status(503).json({ error: "off" });
  if (!same(req.headers["x-album-secret"] || "", secret)) return res.status(403).json({ error: "forbidden" });
  if (req.method !== "POST") return res.status(405).json({ error: "method" });

  const today = new Date().toISOString().slice(0, 10);
  if (today !== day) { day = today; dayCount = 0; }
  if (dayCount >= DAILY_CAP) return res.status(429).json({ error: "busy" });

  const b = body(req);
  const check = b.check === true;
  const text = typeof b.text === "string" ? b.text : "";
  if (!check && (text.length < 40 || text.length > MAX_INPUT)) return res.status(400).json({ error: "input" });

  dayCount++;
  try {
    const r = await fetch(`https://generativelanguage.googleapis.com/v1beta/models/${encodeURIComponent(MODEL)}:generateContent`, {
      method: "POST",
      headers: { "content-type": "application/json", "x-goog-api-key": process.env.GEMINI_API_KEY },
      body: JSON.stringify(check
        ? { contents: [{ role: "user", parts: [{ text: "Réponds juste: ok" }] }], generationConfig: { maxOutputTokens: 20 } }
        : {
            systemInstruction: { parts: [{ text: SYSTEM }] },
            contents: [{ role: "user", parts: [{ text }] }],
            generationConfig: { responseMimeType: "application/json", maxOutputTokens: MAX_OUTPUT, temperature: 0.7 }
          })
    });
    const j = await r.json().catch(() => null);
    if (!r.ok || !j) return res.status(502).json({ error: "upstream", status: r.status });
    const out = (((j.candidates || [])[0] || {}).content || { parts: [] }).parts.map((x) => x.text || "").join("");
    return res.status(200).json({ text: out, model: MODEL });
  } catch (e) {
    return res.status(502).json({ error: "upstream" });
  }
};
