package bench.ledger.desk.playbook;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class PlaybookSeed implements CommandLineRunner {
    private final PlaybookService service;
    private final PlaybookRepository repository;

    public PlaybookSeed(PlaybookService service, PlaybookRepository repository) {
        this.service = service;
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        if (repository.count() > 0) {
            return;
        }
        save("playbook-clay-01", "playbook step 1", "playbook", "Seeded playbook step 1 for clay.", 2);
        save("playbook-clay-02", "playbook step 2", "playbook", "Seeded playbook step 2 for clay.", 3);
        save("playbook-clay-03", "playbook step 3", "playbook", "Seeded playbook step 3 for clay.", 4);
        save("playbook-clay-04", "playbook step 4", "playbook", "Seeded playbook step 4 for clay.", 5);
        save("playbook-clay-05", "playbook step 5", "playbook", "Seeded playbook step 5 for clay.", 1);
        save("playbook-clay-06", "playbook step 6", "playbook", "Seeded playbook step 6 for clay.", 2);
        save("playbook-clay-07", "playbook step 7", "playbook", "Seeded playbook step 7 for clay.", 3);
        save("playbook-clay-08", "playbook step 8", "playbook", "Seeded playbook step 8 for clay.", 4);
        save("playbook-clay-09", "playbook step 9", "playbook", "Seeded playbook step 9 for clay.", 5);
        save("playbook-clay-10", "playbook step 10", "playbook", "Seeded playbook step 10 for clay.", 1);
        save("playbook-clay-11", "playbook step 11", "playbook", "Seeded playbook step 11 for clay.", 2);
        save("playbook-clay-12", "playbook step 12", "playbook", "Seeded playbook step 12 for clay.", 3);
        save("playbook-clay-13", "playbook step 13", "playbook", "Seeded playbook step 13 for clay.", 4);
        save("playbook-clay-14", "playbook step 14", "playbook", "Seeded playbook step 14 for clay.", 5);
        save("playbook-clay-15", "playbook step 15", "playbook", "Seeded playbook step 15 for clay.", 1);
        save("playbook-clay-16", "playbook step 16", "playbook", "Seeded playbook step 16 for clay.", 2);
        save("playbook-clay-17", "playbook step 17", "playbook", "Seeded playbook step 17 for clay.", 3);
        save("playbook-clay-18", "playbook step 18", "playbook", "Seeded playbook step 18 for clay.", 4);
        save("playbook-clay-19", "playbook step 19", "playbook", "Seeded playbook step 19 for clay.", 5);
        save("playbook-clay-20", "playbook step 20", "playbook", "Seeded playbook step 20 for clay.", 1);
        save("playbook-clay-21", "playbook step 21", "playbook", "Seeded playbook step 21 for clay.", 2);
        save("playbook-clay-22", "playbook step 22", "playbook", "Seeded playbook step 22 for clay.", 3);
        save("playbook-clay-23", "playbook step 23", "playbook", "Seeded playbook step 23 for clay.", 4);
        save("playbook-clay-24", "playbook step 24", "playbook", "Seeded playbook step 24 for clay.", 5);
    }

    private void save(String externalId, String title, String lane, String detail, int priority) {
        service.save(new PlaybookCommand(externalId, title, lane, detail, true, priority));
    }
}
