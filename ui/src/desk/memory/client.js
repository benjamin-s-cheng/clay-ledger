import { decide } from "./policy.js";

export const label = "memory edge";

export function draft(command) {
  const detail = String(command.detail || "");
  const note = decide("save", detail, Number(command.priority || 1));
  return {
    externalId: command.externalId || "memory-clay",
    title: command.title || "memory edge",
    lane: command.lane || "memory",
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
      externalId: "memory-clay-" + String(number).padStart(2, "0"),
      title: "memory edge " + number,
      lane: "memory",
      detail: "Seeded memory edge " + number + " for clay.",
      priority: 1 + (number % 5),
    }));
  }
  return seeded;
}
