package bench.ledger.desk.tag;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class TagSeed implements CommandLineRunner {
    private final TagService service;
    private final TagRepository repository;

    public TagSeed(TagService service, TagRepository repository) {
        this.service = service;
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        if (repository.count() > 0) {
            return;
        }
        save("tag-clay-01", "desk tag 1", "tag", "Seeded desk tag 1 for clay.", 2);
        save("tag-clay-02", "desk tag 2", "tag", "Seeded desk tag 2 for clay.", 3);
        save("tag-clay-03", "desk tag 3", "tag", "Seeded desk tag 3 for clay.", 4);
        save("tag-clay-04", "desk tag 4", "tag", "Seeded desk tag 4 for clay.", 5);
        save("tag-clay-05", "desk tag 5", "tag", "Seeded desk tag 5 for clay.", 1);
        save("tag-clay-06", "desk tag 6", "tag", "Seeded desk tag 6 for clay.", 2);
        save("tag-clay-07", "desk tag 7", "tag", "Seeded desk tag 7 for clay.", 3);
        save("tag-clay-08", "desk tag 8", "tag", "Seeded desk tag 8 for clay.", 4);
        save("tag-clay-09", "desk tag 9", "tag", "Seeded desk tag 9 for clay.", 5);
        save("tag-clay-10", "desk tag 10", "tag", "Seeded desk tag 10 for clay.", 1);
        save("tag-clay-11", "desk tag 11", "tag", "Seeded desk tag 11 for clay.", 2);
        save("tag-clay-12", "desk tag 12", "tag", "Seeded desk tag 12 for clay.", 3);
        save("tag-clay-13", "desk tag 13", "tag", "Seeded desk tag 13 for clay.", 4);
        save("tag-clay-14", "desk tag 14", "tag", "Seeded desk tag 14 for clay.", 5);
        save("tag-clay-15", "desk tag 15", "tag", "Seeded desk tag 15 for clay.", 1);
        save("tag-clay-16", "desk tag 16", "tag", "Seeded desk tag 16 for clay.", 2);
        save("tag-clay-17", "desk tag 17", "tag", "Seeded desk tag 17 for clay.", 3);
        save("tag-clay-18", "desk tag 18", "tag", "Seeded desk tag 18 for clay.", 4);
        save("tag-clay-19", "desk tag 19", "tag", "Seeded desk tag 19 for clay.", 5);
        save("tag-clay-20", "desk tag 20", "tag", "Seeded desk tag 20 for clay.", 1);
        save("tag-clay-21", "desk tag 21", "tag", "Seeded desk tag 21 for clay.", 2);
        save("tag-clay-22", "desk tag 22", "tag", "Seeded desk tag 22 for clay.", 3);
        save("tag-clay-23", "desk tag 23", "tag", "Seeded desk tag 23 for clay.", 4);
        save("tag-clay-24", "desk tag 24", "tag", "Seeded desk tag 24 for clay.", 5);
    }

    private void save(String externalId, String title, String lane, String detail, int priority) {
        service.save(new TagCommand(externalId, title, lane, detail, true, priority));
    }
}
