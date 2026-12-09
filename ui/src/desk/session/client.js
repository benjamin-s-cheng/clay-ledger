import { decide } from "./policy.js";

export const label = "chat session";

export function draft(command) {
  const detail = String(command.detail || "");
  const note = decide("save", detail, Number(command.priority || 1));
  return {
    externalId: command.externalId || "session-clay",
    title: command.title || "chat session",
    lane: command.lane || "session",
    detail,
    openItem: !note.startsWith("block:"),
    priority: Number(command.priority || 1),
    note,
  };
}

export function rows() {
  const seeded = [];
  for (let number = 1; number <= 24; number += 1) {
    seeded.push(draft({
      externalId: "session-clay-" + String(number).padStart(2, "0"),
      title: "chat session " + number,
      lane: "session",
      detail: "Seeded chat session " + number + " for clay.",
      priority: 1 + (number % 5),
    }));
  }
  return seeded;
}
