import { decide } from "./policy.js";

export const label = "desk tag";

export function draft(command) {
  const detail = String(command.detail || "");
  const note = decide("save", detail, Number(command.priority || 1));
  return {
    externalId: command.externalId || "tag-clay",
    title: command.title || "desk tag",
    lane: command.lane || "tag",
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
      externalId: "tag-clay-" + String(number).padStart(2, "0"),
      title: "desk tag " + number,
      lane: "tag",
      detail: "Seeded desk tag " + number + " for clay.",
      priority: 1 + (number % 5),
    }));
  }
  return seeded;
}
