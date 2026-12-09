# clay-ledger

A React desk in front of a Spring Boot intake. The browser posts the message. Spring names an intent and drafts a reply that will not promise a refund.

```
mvn spring-boot:run
```

```
cd ui
npm install
npm test
npm run dev
```

The UI reads `VITE_LEDGER_URL` and defaults to `http://localhost:8088`. If Spring is down, the page says so. `npm test` checks the client that reads the JSON.

## Framework modules

Spring Boot modules under `bench.ledger.desk`: JPA entities, repositories, validated commands, services, and REST controllers. H2 is in-memory so `mvn spring-boot:run` creates the tables. A save is refused when the detail promises a refund or asks for a password.
