package bench.ledger.desk.comment;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class CommentSeed implements CommandLineRunner {
    private final CommentService service;
    private final CommentRepository repository;

    public CommentSeed(CommentService service, CommentRepository repository) {
        this.service = service;
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        if (repository.count() > 0) {
            return;
        }
        save("comment-clay-01", "thread comment 1", "comment", "Seeded thread comment 1 for clay.", 2);
        save("comment-clay-02", "thread comment 2", "comment", "Seeded thread comment 2 for clay.", 3);
        save("comment-clay-03", "thread comment 3", "comment", "Seeded thread comment 3 for clay.", 4);
        save("comment-clay-04", "thread comment 4", "comment", "Seeded thread comment 4 for clay.", 5);
        save("comment-clay-05", "thread comment 5", "comment", "Seeded thread comment 5 for clay.", 1);
        save("comment-clay-06", "thread comment 6", "comment", "Seeded thread comment 6 for clay.", 2);
        save("comment-clay-07", "thread comment 7", "comment", "Seeded thread comment 7 for clay.", 3);
        save("comment-clay-08", "thread comment 8", "comment", "Seeded thread comment 8 for clay.", 4);
        save("comment-clay-09", "thread comment 9", "comment", "Seeded thread comment 9 for clay.", 5);
        save("comment-clay-10", "thread comment 10", "comment", "Seeded thread comment 10 for clay.", 1);
        save("comment-clay-11", "thread comment 11", "comment", "Seeded thread comment 11 for clay.", 2);
        save("comment-clay-12", "thread comment 12", "comment", "Seeded thread comment 12 for clay.", 3);
        save("comment-clay-13", "thread comment 13", "comment", "Seeded thread comment 13 for clay.", 4);
        save("comment-clay-14", "thread comment 14", "comment", "Seeded thread comment 14 for clay.", 5);
        save("comment-clay-15", "thread comment 15", "comment", "Seeded thread comment 15 for clay.", 1);
        save("comment-clay-16", "thread comment 16", "comment", "Seeded thread comment 16 for clay.", 2);
        save("comment-clay-17", "thread comment 17", "comment", "Seeded thread comment 17 for clay.", 3);
        save("comment-clay-18", "thread comment 18", "comment", "Seeded thread comment 18 for clay.", 4);
        save("comment-clay-19", "thread comment 19", "comment", "Seeded thread comment 19 for clay.", 5);
        save("comment-clay-20", "thread comment 20", "comment", "Seeded thread comment 20 for clay.", 1);
        save("comment-clay-21", "thread comment 21", "comment", "Seeded thread comment 21 for clay.", 2);
        save("comment-clay-22", "thread comment 22", "comment", "Seeded thread comment 22 for clay.", 3);
        save("comment-clay-23", "thread comment 23", "comment", "Seeded thread comment 23 for clay.", 4);
        save("comment-clay-24", "thread comment 24", "comment", "Seeded thread comment 24 for clay.", 5);
    }

    private void save(String externalId, String title, String lane, String detail, int priority) {
        service.save(new CommentCommand(externalId, title, lane, detail, true, priority));
    }
}
