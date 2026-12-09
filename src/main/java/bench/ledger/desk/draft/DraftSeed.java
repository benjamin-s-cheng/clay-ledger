package bench.ledger.desk.draft;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DraftSeed implements CommandLineRunner {
    private final DraftService service;
    private final DraftRepository repository;

    public DraftSeed(DraftService service, DraftRepository repository) {
        this.service = service;
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        if (repository.count() > 0) {
            return;
        }
        save("draft-clay-01", "reply draft 1", "draft", "Seeded reply draft 1 for clay.", 2);
        save("draft-clay-02", "reply draft 2", "draft", "Seeded reply draft 2 for clay.", 3);
        save("draft-clay-03", "reply draft 3", "draft", "Seeded reply draft 3 for clay.", 4);
        save("draft-clay-04", "reply draft 4", "draft", "Seeded reply draft 4 for clay.", 5);
        save("draft-clay-05", "reply draft 5", "draft", "Seeded reply draft 5 for clay.", 1);
        save("draft-clay-06", "reply draft 6", "draft", "Seeded reply draft 6 for clay.", 2);
        save("draft-clay-07", "reply draft 7", "draft", "Seeded reply draft 7 for clay.", 3);
        save("draft-clay-08", "reply draft 8", "draft", "Seeded reply draft 8 for clay.", 4);
        save("draft-clay-09", "reply draft 9", "draft", "Seeded reply draft 9 for clay.", 5);
        save("draft-clay-10", "reply draft 10", "draft", "Seeded reply draft 10 for clay.", 1);
        save("draft-clay-11", "reply draft 11", "draft", "Seeded reply draft 11 for clay.", 2);
        save("draft-clay-12", "reply draft 12", "draft", "Seeded reply draft 12 for clay.", 3);
        save("draft-clay-13", "reply draft 13", "draft", "Seeded reply draft 13 for clay.", 4);
        save("draft-clay-14", "reply draft 14", "draft", "Seeded reply draft 14 for clay.", 5);
        save("draft-clay-15", "reply draft 15", "draft", "Seeded reply draft 15 for clay.", 1);
        save("draft-clay-16", "reply draft 16", "draft", "Seeded reply draft 16 for clay.", 2);
        save("draft-clay-17", "reply draft 17", "draft", "Seeded reply draft 17 for clay.", 3);
        save("draft-clay-18", "reply draft 18", "draft", "Seeded reply draft 18 for clay.", 4);
        save("draft-clay-19", "reply draft 19", "draft", "Seeded reply draft 19 for clay.", 5);
        save("draft-clay-20", "reply draft 20", "draft", "Seeded reply draft 20 for clay.", 1);
        save("draft-clay-21", "reply draft 21", "draft", "Seeded reply draft 21 for clay.", 2);
        save("draft-clay-22", "reply draft 22", "draft", "Seeded reply draft 22 for clay.", 3);
        save("draft-clay-23", "reply draft 23", "draft", "Seeded reply draft 23 for clay.", 4);
        save("draft-clay-24", "reply draft 24", "draft", "Seeded reply draft 24 for clay.", 5);
    }

    private void save(String externalId, String title, String lane, String detail, int priority) {
        service.save(new DraftCommand(externalId, title, lane, detail, true, priority));
    }
}
