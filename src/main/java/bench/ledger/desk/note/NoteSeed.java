package bench.ledger.desk.note;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class NoteSeed implements CommandLineRunner {
    private final NoteService service;
    private final NoteRepository repository;

    public NoteSeed(NoteService service, NoteRepository repository) {
        this.service = service;
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        if (repository.count() > 0) {
            return;
        }
        save("note-clay-01", "bench note 1", "note", "Seeded bench note 1 for clay.", 2);
        save("note-clay-02", "bench note 2", "note", "Seeded bench note 2 for clay.", 3);
        save("note-clay-03", "bench note 3", "note", "Seeded bench note 3 for clay.", 4);
        save("note-clay-04", "bench note 4", "note", "Seeded bench note 4 for clay.", 5);
        save("note-clay-05", "bench note 5", "note", "Seeded bench note 5 for clay.", 1);
        save("note-clay-06", "bench note 6", "note", "Seeded bench note 6 for clay.", 2);
        save("note-clay-07", "bench note 7", "note", "Seeded bench note 7 for clay.", 3);
        save("note-clay-08", "bench note 8", "note", "Seeded bench note 8 for clay.", 4);
        save("note-clay-09", "bench note 9", "note", "Seeded bench note 9 for clay.", 5);
        save("note-clay-10", "bench note 10", "note", "Seeded bench note 10 for clay.", 1);
        save("note-clay-11", "bench note 11", "note", "Seeded bench note 11 for clay.", 2);
        save("note-clay-12", "bench note 12", "note", "Seeded bench note 12 for clay.", 3);
        save("note-clay-13", "bench note 13", "note", "Seeded bench note 13 for clay.", 4);
        save("note-clay-14", "bench note 14", "note", "Seeded bench note 14 for clay.", 5);
        save("note-clay-15", "bench note 15", "note", "Seeded bench note 15 for clay.", 1);
        save("note-clay-16", "bench note 16", "note", "Seeded bench note 16 for clay.", 2);
        save("note-clay-17", "bench note 17", "note", "Seeded bench note 17 for clay.", 3);
        save("note-clay-18", "bench note 18", "note", "Seeded bench note 18 for clay.", 4);
        save("note-clay-19", "bench note 19", "note", "Seeded bench note 19 for clay.", 5);
        save("note-clay-20", "bench note 20", "note", "Seeded bench note 20 for clay.", 1);
        save("note-clay-21", "bench note 21", "note", "Seeded bench note 21 for clay.", 2);
        save("note-clay-22", "bench note 22", "note", "Seeded bench note 22 for clay.", 3);
        save("note-clay-23", "bench note 23", "note", "Seeded bench note 23 for clay.", 4);
        save("note-clay-24", "bench note 24", "note", "Seeded bench note 24 for clay.", 5);
    }

    private void save(String externalId, String title, String lane, String detail, int priority) {
        service.save(new NoteCommand(externalId, title, lane, detail, true, priority));
    }
}
