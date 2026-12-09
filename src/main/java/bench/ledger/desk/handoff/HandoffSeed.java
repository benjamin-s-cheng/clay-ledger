package bench.ledger.desk.handoff;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class HandoffSeed implements CommandLineRunner {
    private final HandoffService service;
    private final HandoffRepository repository;

    public HandoffSeed(HandoffService service, HandoffRepository repository) {
        this.service = service;
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        if (repository.count() > 0) {
            return;
        }
        save("handoff-clay-01", "specialist handoff 1", "handoff", "Seeded specialist handoff 1 for clay.", 2);
        save("handoff-clay-02", "specialist handoff 2", "handoff", "Seeded specialist handoff 2 for clay.", 3);
        save("handoff-clay-03", "specialist handoff 3", "handoff", "Seeded specialist handoff 3 for clay.", 4);
        save("handoff-clay-04", "specialist handoff 4", "handoff", "Seeded specialist handoff 4 for clay.", 5);
        save("handoff-clay-05", "specialist handoff 5", "handoff", "Seeded specialist handoff 5 for clay.", 1);
        save("handoff-clay-06", "specialist handoff 6", "handoff", "Seeded specialist handoff 6 for clay.", 2);
        save("handoff-clay-07", "specialist handoff 7", "handoff", "Seeded specialist handoff 7 for clay.", 3);
        save("handoff-clay-08", "specialist handoff 8", "handoff", "Seeded specialist handoff 8 for clay.", 4);
        save("handoff-clay-09", "specialist handoff 9", "handoff", "Seeded specialist handoff 9 for clay.", 5);
        save("handoff-clay-10", "specialist handoff 10", "handoff", "Seeded specialist handoff 10 for clay.", 1);
        save("handoff-clay-11", "specialist handoff 11", "handoff", "Seeded specialist handoff 11 for clay.", 2);
        save("handoff-clay-12", "specialist handoff 12", "handoff", "Seeded specialist handoff 12 for clay.", 3);
        save("handoff-clay-13", "specialist handoff 13", "handoff", "Seeded specialist handoff 13 for clay.", 4);
        save("handoff-clay-14", "specialist handoff 14", "handoff", "Seeded specialist handoff 14 for clay.", 5);
        save("handoff-clay-15", "specialist handoff 15", "handoff", "Seeded specialist handoff 15 for clay.", 1);
        save("handoff-clay-16", "specialist handoff 16", "handoff", "Seeded specialist handoff 16 for clay.", 2);
        save("handoff-clay-17", "specialist handoff 17", "handoff", "Seeded specialist handoff 17 for clay.", 3);
        save("handoff-clay-18", "specialist handoff 18", "handoff", "Seeded specialist handoff 18 for clay.", 4);
        save("handoff-clay-19", "specialist handoff 19", "handoff", "Seeded specialist handoff 19 for clay.", 5);
        save("handoff-clay-20", "specialist handoff 20", "handoff", "Seeded specialist handoff 20 for clay.", 1);
        save("handoff-clay-21", "specialist handoff 21", "handoff", "Seeded specialist handoff 21 for clay.", 2);
        save("handoff-clay-22", "specialist handoff 22", "handoff", "Seeded specialist handoff 22 for clay.", 3);
        save("handoff-clay-23", "specialist handoff 23", "handoff", "Seeded specialist handoff 23 for clay.", 4);
        save("handoff-clay-24", "specialist handoff 24", "handoff", "Seeded specialist handoff 24 for clay.", 5);
    }

    private void save(String externalId, String title, String lane, String detail, int priority) {
        service.save(new HandoffCommand(externalId, title, lane, detail, true, priority));
    }
}
