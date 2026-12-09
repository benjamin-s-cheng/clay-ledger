package bench.ledger.desk.outage;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class OutageSeed implements CommandLineRunner {
    private final OutageService service;
    private final OutageRepository repository;

    public OutageSeed(OutageService service, OutageRepository repository) {
        this.service = service;
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        if (repository.count() > 0) {
            return;
        }
        save("outage-clay-01", "outage note 1", "outage", "Seeded outage note 1 for clay.", 2);
        save("outage-clay-02", "outage note 2", "outage", "Seeded outage note 2 for clay.", 3);
        save("outage-clay-03", "outage note 3", "outage", "Seeded outage note 3 for clay.", 4);
        save("outage-clay-04", "outage note 4", "outage", "Seeded outage note 4 for clay.", 5);
        save("outage-clay-05", "outage note 5", "outage", "Seeded outage note 5 for clay.", 1);
        save("outage-clay-06", "outage note 6", "outage", "Seeded outage note 6 for clay.", 2);
        save("outage-clay-07", "outage note 7", "outage", "Seeded outage note 7 for clay.", 3);
        save("outage-clay-08", "outage note 8", "outage", "Seeded outage note 8 for clay.", 4);
        save("outage-clay-09", "outage note 9", "outage", "Seeded outage note 9 for clay.", 5);
        save("outage-clay-10", "outage note 10", "outage", "Seeded outage note 10 for clay.", 1);
        save("outage-clay-11", "outage note 11", "outage", "Seeded outage note 11 for clay.", 2);
        save("outage-clay-12", "outage note 12", "outage", "Seeded outage note 12 for clay.", 3);
        save("outage-clay-13", "outage note 13", "outage", "Seeded outage note 13 for clay.", 4);
        save("outage-clay-14", "outage note 14", "outage", "Seeded outage note 14 for clay.", 5);
        save("outage-clay-15", "outage note 15", "outage", "Seeded outage note 15 for clay.", 1);
        save("outage-clay-16", "outage note 16", "outage", "Seeded outage note 16 for clay.", 2);
        save("outage-clay-17", "outage note 17", "outage", "Seeded outage note 17 for clay.", 3);
        save("outage-clay-18", "outage note 18", "outage", "Seeded outage note 18 for clay.", 4);
        save("outage-clay-19", "outage note 19", "outage", "Seeded outage note 19 for clay.", 5);
        save("outage-clay-20", "outage note 20", "outage", "Seeded outage note 20 for clay.", 1);
        save("outage-clay-21", "outage note 21", "outage", "Seeded outage note 21 for clay.", 2);
        save("outage-clay-22", "outage note 22", "outage", "Seeded outage note 22 for clay.", 3);
        save("outage-clay-23", "outage note 23", "outage", "Seeded outage note 23 for clay.", 4);
        save("outage-clay-24", "outage note 24", "outage", "Seeded outage note 24 for clay.", 5);
    }

    private void save(String externalId, String title, String lane, String detail, int priority) {
        service.save(new OutageCommand(externalId, title, lane, detail, true, priority));
    }
}
