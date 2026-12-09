import { decide } from "./policy.js";

export const label = "shop customer";

export function draft(command) {
  const detail = String(command.detail || "");
  const note = decide("save", detail, Number(command.priority || 1));
  return {
    externalId: command.externalId || "customer-clay",
    title: command.title || "shop customer",
    lane: command.lane || "customer",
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
      externalId: "customer-clay-" + String(number).padStart(2, "0"),
      title: "shop customer " + number,
      lane: "customer",
      detail: "Seeded shop customer " + number + " for clay.",
      priority: 1 + (number % 5),
    }));
  }
  return seeded;
}
