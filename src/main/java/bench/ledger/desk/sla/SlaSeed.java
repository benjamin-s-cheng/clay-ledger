package bench.ledger.desk.sla;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class SlaSeed implements CommandLineRunner {
    private final SlaService service;
    private final SlaRepository repository;

    public SlaSeed(SlaService service, SlaRepository repository) {
        this.service = service;
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        if (repository.count() > 0) {
            return;
        }
        save("sla-clay-01", "sla clock 1", "sla", "Seeded sla clock 1 for clay.", 2);
        save("sla-clay-02", "sla clock 2", "sla", "Seeded sla clock 2 for clay.", 3);
        save("sla-clay-03", "sla clock 3", "sla", "Seeded sla clock 3 for clay.", 4);
        save("sla-clay-04", "sla clock 4", "sla", "Seeded sla clock 4 for clay.", 5);
        save("sla-clay-05", "sla clock 5", "sla", "Seeded sla clock 5 for clay.", 1);
        save("sla-clay-06", "sla clock 6", "sla", "Seeded sla clock 6 for clay.", 2);
        save("sla-clay-07", "sla clock 7", "sla", "Seeded sla clock 7 for clay.", 3);
        save("sla-clay-08", "sla clock 8", "sla", "Seeded sla clock 8 for clay.", 4);
        save("sla-clay-09", "sla clock 9", "sla", "Seeded sla clock 9 for clay.", 5);
        save("sla-clay-10", "sla clock 10", "sla", "Seeded sla clock 10 for clay.", 1);
        save("sla-clay-11", "sla clock 11", "sla", "Seeded sla clock 11 for clay.", 2);
        save("sla-clay-12", "sla clock 12", "sla", "Seeded sla clock 12 for clay.", 3);
        save("sla-clay-13", "sla clock 13", "sla", "Seeded sla clock 13 for clay.", 4);
        save("sla-clay-14", "sla clock 14", "sla", "Seeded sla clock 14 for clay.", 5);
        save("sla-clay-15", "sla clock 15", "sla", "Seeded sla clock 15 for clay.", 1);
        save("sla-clay-16", "sla clock 16", "sla", "Seeded sla clock 16 for clay.", 2);
        save("sla-clay-17", "sla clock 17", "sla", "Seeded sla clock 17 for clay.", 3);
        save("sla-clay-18", "sla clock 18", "sla", "Seeded sla clock 18 for clay.", 4);
        save("sla-clay-19", "sla clock 19", "sla", "Seeded sla clock 19 for clay.", 5);
        save("sla-clay-20", "sla clock 20", "sla", "Seeded sla clock 20 for clay.", 1);
        save("sla-clay-21", "sla clock 21", "sla", "Seeded sla clock 21 for clay.", 2);
        save("sla-clay-22", "sla clock 22", "sla", "Seeded sla clock 22 for clay.", 3);
        save("sla-clay-23", "sla clock 23", "sla", "Seeded sla clock 23 for clay.", 4);
        save("sla-clay-24", "sla clock 24", "sla", "Seeded sla clock 24 for clay.", 5);
    }

    private void save(String externalId, String title, String lane, String detail, int priority) {
        service.save(new SlaCommand(externalId, title, lane, detail, true, priority));
    }
}
