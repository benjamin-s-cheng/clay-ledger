package bench.ledger.desk.attachment;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class AttachmentSeed implements CommandLineRunner {
    private final AttachmentService service;
    private final AttachmentRepository repository;

    public AttachmentSeed(AttachmentService service, AttachmentRepository repository) {
        this.service = service;
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        if (repository.count() > 0) {
            return;
        }
        save("attachment-clay-01", "file attachment 1", "attachment", "Seeded file attachment 1 for clay.", 2);
        save("attachment-clay-02", "file attachment 2", "attachment", "Seeded file attachment 2 for clay.", 3);
        save("attachment-clay-03", "file attachment 3", "attachment", "Seeded file attachment 3 for clay.", 4);
        save("attachment-clay-04", "file attachment 4", "attachment", "Seeded file attachment 4 for clay.", 5);
        save("attachment-clay-05", "file attachment 5", "attachment", "Seeded file attachment 5 for clay.", 1);
        save("attachment-clay-06", "file attachment 6", "attachment", "Seeded file attachment 6 for clay.", 2);
        save("attachment-clay-07", "file attachment 7", "attachment", "Seeded file attachment 7 for clay.", 3);
        save("attachment-clay-08", "file attachment 8", "attachment", "Seeded file attachment 8 for clay.", 4);
        save("attachment-clay-09", "file attachment 9", "attachment", "Seeded file attachment 9 for clay.", 5);
        save("attachment-clay-10", "file attachment 10", "attachment", "Seeded file attachment 10 for clay.", 1);
        save("attachment-clay-11", "file attachment 11", "attachment", "Seeded file attachment 11 for clay.", 2);
        save("attachment-clay-12", "file attachment 12", "attachment", "Seeded file attachment 12 for clay.", 3);
        save("attachment-clay-13", "file attachment 13", "attachment", "Seeded file attachment 13 for clay.", 4);
        save("attachment-clay-14", "file attachment 14", "attachment", "Seeded file attachment 14 for clay.", 5);
        save("attachment-clay-15", "file attachment 15", "attachment", "Seeded file attachment 15 for clay.", 1);
        save("attachment-clay-16", "file attachment 16", "attachment", "Seeded file attachment 16 for clay.", 2);
        save("attachment-clay-17", "file attachment 17", "attachment", "Seeded file attachment 17 for clay.", 3);
        save("attachment-clay-18", "file attachment 18", "attachment", "Seeded file attachment 18 for clay.", 4);
        save("attachment-clay-19", "file attachment 19", "attachment", "Seeded file attachment 19 for clay.", 5);
        save("attachment-clay-20", "file attachment 20", "attachment", "Seeded file attachment 20 for clay.", 1);
        save("attachment-clay-21", "file attachment 21", "attachment", "Seeded file attachment 21 for clay.", 2);
        save("attachment-clay-22", "file attachment 22", "attachment", "Seeded file attachment 22 for clay.", 3);
        save("attachment-clay-23", "file attachment 23", "attachment", "Seeded file attachment 23 for clay.", 4);
        save("attachment-clay-24", "file attachment 24", "attachment", "Seeded file attachment 24 for clay.", 5);
    }

    private void save(String externalId, String title, String lane, String detail, int priority) {
        service.save(new AttachmentCommand(externalId, title, lane, detail, true, priority));
    }
}
