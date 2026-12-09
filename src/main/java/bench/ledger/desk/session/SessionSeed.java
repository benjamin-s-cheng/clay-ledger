package bench.ledger.desk.session;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class SessionSeed implements CommandLineRunner {
    private final SessionService service;
    private final SessionRepository repository;

    public SessionSeed(SessionService service, SessionRepository repository) {
        this.service = service;
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        if (repository.count() > 0) {
            return;
        }
        save("session-clay-01", "chat session 1", "session", "Seeded chat session 1 for clay.", 2);
        save("session-clay-02", "chat session 2", "session", "Seeded chat session 2 for clay.", 3);
        save("session-clay-03", "chat session 3", "session", "Seeded chat session 3 for clay.", 4);
        save("session-clay-04", "chat session 4", "session", "Seeded chat session 4 for clay.", 5);
        save("session-clay-05", "chat session 5", "session", "Seeded chat session 5 for clay.", 1);
        save("session-clay-06", "chat session 6", "session", "Seeded chat session 6 for clay.", 2);
        save("session-clay-07", "chat session 7", "session", "Seeded chat session 7 for clay.", 3);
        save("session-clay-08", "chat session 8", "session", "Seeded chat session 8 for clay.", 4);
        save("session-clay-09", "chat session 9", "session", "Seeded chat session 9 for clay.", 5);
        save("session-clay-10", "chat session 10", "session", "Seeded chat session 10 for clay.", 1);
        save("session-clay-11", "chat session 11", "session", "Seeded chat session 11 for clay.", 2);
        save("session-clay-12", "chat session 12", "session", "Seeded chat session 12 for clay.", 3);
        save("session-clay-13", "chat session 13", "session", "Seeded chat session 13 for clay.", 4);
        save("session-clay-14", "chat session 14", "session", "Seeded chat session 14 for clay.", 5);
        save("session-clay-15", "chat session 15", "session", "Seeded chat session 15 for clay.", 1);
        save("session-clay-16", "chat session 16", "session", "Seeded chat session 16 for clay.", 2);
        save("session-clay-17", "chat session 17", "session", "Seeded chat session 17 for clay.", 3);
        save("session-clay-18", "chat session 18", "session", "Seeded chat session 18 for clay.", 4);
        save("session-clay-19", "chat session 19", "session", "Seeded chat session 19 for clay.", 5);
        save("session-clay-20", "chat session 20", "session", "Seeded chat session 20 for clay.", 1);
        save("session-clay-21", "chat session 21", "session", "Seeded chat session 21 for clay.", 2);
        save("session-clay-22", "chat session 22", "session", "Seeded chat session 22 for clay.", 3);
        save("session-clay-23", "chat session 23", "session", "Seeded chat session 23 for clay.", 4);
        save("session-clay-24", "chat session 24", "session", "Seeded chat session 24 for clay.", 5);
    }

    private void save(String externalId, String title, String lane, String detail, int priority) {
        service.save(new SessionCommand(externalId, title, lane, detail, true, priority));
    }
}
