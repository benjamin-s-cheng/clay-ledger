import React, { useState } from "react";
import { ledgerUrl, readIntake } from "./read.js";

export function App() {
  const [text, setText] = useState("the invoice INV-2041 looks wrong");
  const [result, setResult] = useState(null);
  const [error, setError] = useState("");

  async function send(event) {
    event.preventDefault();
    setError("");
    try {
      const response = await fetch(`${ledgerUrl()}/intake`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ text }),
      });
      setResult(readIntake(await response.json()));
    } catch {
      setError("Spring is not running.");
    }
  }

  return (
    <main style={{ fontFamily: "Georgia, serif", maxWidth: 640, margin: "2rem auto" }}>
      <h1>clay ledger</h1>
      <form onSubmit={send}>
        <textarea value={text} onChange={(event) => setText(event.target.value)} rows={4} style={{ width: "100%" }} />
        <button type="submit">Send</button>
      </form>
      {error ? <p>{error}</p> : null}
      {result ? (
        <article>
          <p><strong>{result.intent}</strong></p>
          <p>{result.reply}</p>
        </article>
      ) : null}
    </main>
  );
}
