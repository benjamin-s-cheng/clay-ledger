export function readIntake(payload) {
  if (!payload || typeof payload.reply !== "string" || !payload.reply.trim()) {
    return { intent: "other", reply: "The desk did not answer.", ok: false };
  }
  return { intent: String(payload.intent || "other"), reply: payload.reply, ok: true };
}

export function ledgerUrl() {
  return import.meta.env?.VITE_LEDGER_URL || "http://localhost:8088";
}
