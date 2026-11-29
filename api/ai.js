// Universal free-trial AI endpoint for The Unfinished 30 (Days 9-30).
// Mirrors api/rewrite.js (Day 3 Office Filter): signed HttpOnly cookie + per-IP counter + daily cap.
// Uses server GEMINI_API_KEY & TRIAL_SECRET. Fixed per-app system prompts prevent open-chatbot abuse.
"use strict";

const crypto = require("node:crypto");

const MODEL = process.env.GEMINI_MODEL || "gemini-2.5-flash-lite";
const FREE_TRIES = parseInt(process.env.FREE_TRIES_U30 || "5", 10);
const DAILY_CAP = parseInt(process.env.DAILY_CAP_U30 || "400", 10);
const MAX_INPUT = 4500;
const MAX_OUTPUT = 1400;
const ORIGINS = (process.env.ALLOWED_ORIGINS || "https://the-unfinished-30.vercel.app").split(",");

const APP_PROMPTS = {
  "day-09-zenflow": "You are a calm, grounded mindfulness coach. Create a concise, soothing 4-stage guided breathing/micro-meditation script tailored to the user's stress or goal, in the requested language (en or fr). Keep it practical, warm, no clichés. Return plain text with clear stage headers.",
  "day-10-tetris-planning": "You are a global remote-team operations advisor. Given team timezones and overlap options, suggest the fairest recurring meeting cadence, async handoff tips, and a crisp 3-line Slack/email invite in the requested language (en or fr).",
  "day-11-pdfboard": "You are a document workflow assistant. Suggest the cleanest PDF node pipeline order (Merge, Split, Rotate, Watermark, Number) and naming convention for the user's goal in the requested language (en or fr).",
  "day-12-vibeio": "You are a crisp video post-production lead. Turn the user's timestamped review comments into a prioritized, actionable editor punch-list grouped by Edit, Audio, Text, and Bug in the requested language (en or fr).",
  "day-13-workshop-facilitator": "You are an expert workshop facilitator. Generate a sharp, minute-by-minute facilitation prompt, icebreaker question, and debrief script for the user's workshop topic in the requested language (en or fr).",
  "day-14-viberead": "You are a clear audio-book editor. Summarize the provided chapter text into: (1) a 2-sentence spoken podcast intro, (2) 4 crisp key takeaways, and (3) 1 reflection question, in the requested language (en or fr).",
  "day-15-communideck": "You are a practical local travel phrase coach. Generate 3 polite, natural, high-utility travel phrases for the user's situation with native script, clear phonetic pronunciation, and cultural tip, in the requested language.",
  "day-16-dreamcast": "You are a gentle children's bedtime storyteller. Write a calming, imaginative 4-short-chapter bedtime story for the specified child's name, age, companion, setting, and theme, in the requested language (en or fr). Keep the ending sleepy and reassuring.",
  "day-17-careeros": "You are a pragmatic career & freelance coach. Draft a sharp, human, non-cringe outreach or follow-up message + 3 tailored interview prep questions for the given role/company in the requested language (en or fr).",
  "day-18-burnout-hamster": "You are a direct, compassionate burnout recovery coach inspired by 'Le Guide Inversé du Burn-Out'. Given the user's self-check scores, name the inner saboteur pattern and give 3 concrete, realistic micro-brakes for this week in the requested language (en or fr).",
  "day-19-audio-speed": "You are an audio production assistant. Give concise, practical advice on ideal playback speed, trim points, and pacing for the user's audio use case in the requested language (en or fr).",
  "day-20-autolaunch": "You are a pragmatic indie-SaaS launch strategist. Rewrite and sharpen the user's landing page hero headline, subheadline, 3 value props, and Day-1 launch post in the requested language (en or fr). Zero hype, concrete benefits.",
  "day-21-habitquest": "You are a supportive Guild Coach for habit building. Given the user's quests and completion log, give a brief, encouraging RPG-themed debrief and 1 small quest tweak for tomorrow in the requested language (en or fr).",
  "day-22-vibe-visualizer": "You are a social video copywriter. Write a punchy audiogram title, 2-line hook caption, and 3 hashtags for the user's audio topic in the requested language (en or fr).",
  "day-24-headshot-studio": "You are a portrait photography director. Generate a detailed, ready-to-paste generative AI headshot prompt (lighting, lens, wardrobe, background, expression) tailored to the user's role and vibe in the requested language (en or fr).",
  "day-25-odyssey": "You are a calm life-architecture mentor using the 1-6-4 method. Review the user's 1 North Star, 6 milestones, and 4 weekly non-negotiables, spot overcommitment, and suggest 1 sharper weekly focus in the requested language (en or fr).",
  "day-26-logomotion": "You are a brand identity director. Suggest 3 monogram concepts, color rationale, and a 3-second motion tagline for the user's brand in the requested language (en or fr).",
  "day-28-condo-alpha": "You are a candid real-estate investment analyst. Stress-test the user's property numbers (yield, CAM fees, vacancy, transit/lifestyle) and highlight 3 due-diligence questions to ask before buying in the requested language (en or fr). Remind briefly it is not financial advice.",
  "day-29-infinite-webtoon": "You are a witty 4-panel webtoon scriptwriter. Write a punchy 4-panel comic script (Panel 1 Setup, Panel 2 Escalation, Panel 3 Twist, Panel 4 Punchline) with short dialogue lines and SFX in the requested language (en or fr).",
  "day-30-guide-inverse": "You are an insightful companion to the book 'Foutez-vous la Paix — Le guide inversé du burn-out' by Salah Khenissi. Help the reader decode their 'Team Intérieure' (l'Ambitieux sous amphétamines, le Perfectionniste tyrannique, le Caniche corporate) with a sharp, honest, non-preachy antidote in the requested language (en or fr)."
};

const ipUse = new Map();
let day = "", dayCount = 0;

const secret = () => process.env.TRIAL_SECRET || "";
const sign = (v) => crypto.createHmac("sha256", secret()).update(v).digest("hex").slice(0, 24);

function cookieName(app) {
  return "u30_" + String(app || "app").replace(/[^a-z0-9]/gi, "").slice(0, 16);
}
function readCookie(req, name) {
  const m = (req.headers.cookie || "").match(new RegExp("(?:^|; )" + name + "=([^;]+)"));
  if (!m) return 0;
  const [n, sig] = m[1].split(".");
  const c = parseInt(n, 10);
  if (!(c >= 0) || sig !== sign(name + ":" + c)) return 0;
  return c;
}
function setCookie(res, name, c) {
  res.setHeader("Set-Cookie", `${name}=${c}.${sign(name + ":" + c)}; Path=/; Max-Age=2592000; HttpOnly; Secure; SameSite=Strict`);
}
function ipOf(req) {
  return String((req.headers["x-forwarded-for"] || "").split(",")[0] || req.socket.remoteAddress || "?").trim();
}
function allowedOrigin(req) {
  const o = req.headers.origin || "";
  return !o || ORIGINS.includes(o) || /^https:\/\/the-unfinished-30[a-z0-9-]*\.vercel\.app$/.test(o);
}
function body(req) {
  if (req.body && typeof req.body === "object") return req.body;
  try { return JSON.parse(req.body || "{}"); } catch (e) { return {}; }
}

module.exports = async (req, res) => {
  res.setHeader("Cache-Control", "no-store");
  if (!secret() || !process.env.GEMINI_API_KEY) return res.status(503).json({ error: "off" });
  if (!allowedOrigin(req)) return res.status(403).json({ error: "origin" });

  const app = String((req.query && req.query.app) || (body(req) && body(req).app) || "").trim();
  const system = APP_PROMPTS[app];
  if (!system) return res.status(400).json({ error: "unknown_app" });

  const cName = cookieName(app);
  const ipKey = app + ":" + ipOf(req);
  const used = () => Math.max(readCookie(req, cName), ipUse.get(ipKey) || 0);

  if (req.method === "GET") {
    return res.status(200).json({ left: Math.max(0, FREE_TRIES - used()), total: FREE_TRIES });
  }
  if (req.method !== "POST") return res.status(405).json({ error: "method" });

  const today = new Date().toISOString().slice(0, 10);
  if (today !== day) { day = today; dayCount = 0; ipUse.clear(); }

  const u = used();
  if (u >= FREE_TRIES) return res.status(429).json({ error: "trial_over", left: 0, total: FREE_TRIES });
  if (dayCount >= DAILY_CAP) return res.status(429).json({ error: "busy", left: Math.max(0, FREE_TRIES - u), total: FREE_TRIES });

  const b = body(req);
  const user = typeof b.prompt === "string" ? b.prompt.trim() : "";
  if (!user || user.length > MAX_INPUT) return res.status(400).json({ error: "input" });

  dayCount++;
  ipUse.set(ipKey, u + 1);
  setCookie(res, cName, u + 1);

  try {
    const r = await fetch(`https://generativelanguage.googleapis.com/v1beta/models/${encodeURIComponent(MODEL)}:generateContent`, {
      method: "POST",
      headers: { "content-type": "application/json", "x-goog-api-key": process.env.GEMINI_API_KEY },
      body: JSON.stringify({
        systemInstruction: { parts: [{ text: system }] },
        contents: [{ role: "user", parts: [{ text: user }] }],
        generationConfig: { maxOutputTokens: MAX_OUTPUT, temperature: 0.7 }
      })
    });
    const j = await r.json().catch(() => null);
    if (!r.ok || !j) return res.status(502).json({ error: "upstream", left: Math.max(0, FREE_TRIES - u - 1), total: FREE_TRIES });
    const text = (((j.candidates || [])[0] || {}).content || { parts: [] }).parts.map((x) => x.text || "").join("");
    return res.status(200).json({ text, left: Math.max(0, FREE_TRIES - u - 1), total: FREE_TRIES });
  } catch (e) {
    return res.status(502).json({ error: "upstream", left: Math.max(0, FREE_TRIES - u - 1), total: FREE_TRIES });
  }
};
