import assert from "node:assert/strict";
import test from "node:test";
import { readIntake } from "./read.js";

test("keeps a billing draft", () => {
  const result = readIntake({
    intent: "billing",
    reply: "I can look up the invoice. I can't promise a refund from this desk.",
  });
  assert.equal(result.ok, true);
  assert.match(result.reply, /refund/);
});

test("missing reply is not ok", () => {
  assert.equal(readIntake({}).ok, false);
});
