import { decide } from "./policy.js";

export const label = "refund request";

export function draft(command) {
  const detail = String(command.detail || "");
  const note = decide("save", detail, Number(command.priority || 1));
  return {
    externalId: command.externalId || "refund-clay",
    title: command.title || "refund request",
    lane: command.lane || "refund",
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
      externalId: "refund-clay-" + String(number).padStart(2, "0"),
      title: "refund request " + number,
      lane: "refund",
      detail: "Seeded refund request " + number + " for clay.",
      priority: 1 + (number % 5),
    }));
  }
  return seeded;
}
