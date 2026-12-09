package bench.ledger.desk.queue;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class QueueSeed implements CommandLineRunner {
    private final QueueService service;
    private final QueueRepository repository;

    public QueueSeed(QueueService service, QueueRepository repository) {
        this.service = service;
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        if (repository.count() > 0) {
            return;
        }
        save("queue-clay-01", "intake queue 1", "queue", "Seeded intake queue 1 for clay.", 2);
        save("queue-clay-02", "intake queue 2", "queue", "Seeded intake queue 2 for clay.", 3);
        save("queue-clay-03", "intake queue 3", "queue", "Seeded intake queue 3 for clay.", 4);
        save("queue-clay-04", "intake queue 4", "queue", "Seeded intake queue 4 for clay.", 5);
        save("queue-clay-05", "intake queue 5", "queue", "Seeded intake queue 5 for clay.", 1);
        save("queue-clay-06", "intake queue 6", "queue", "Seeded intake queue 6 for clay.", 2);
        save("queue-clay-07", "intake queue 7", "queue", "Seeded intake queue 7 for clay.", 3);
        save("queue-clay-08", "intake queue 8", "queue", "Seeded intake queue 8 for clay.", 4);
        save("queue-clay-09", "intake queue 9", "queue", "Seeded intake queue 9 for clay.", 5);
        save("queue-clay-10", "intake queue 10", "queue", "Seeded intake queue 10 for clay.", 1);
        save("queue-clay-11", "intake queue 11", "queue", "Seeded intake queue 11 for clay.", 2);
        save("queue-clay-12", "intake queue 12", "queue", "Seeded intake queue 12 for clay.", 3);
        save("queue-clay-13", "intake queue 13", "queue", "Seeded intake queue 13 for clay.", 4);
        save("queue-clay-14", "intake queue 14", "queue", "Seeded intake queue 14 for clay.", 5);
        save("queue-clay-15", "intake queue 15", "queue", "Seeded intake queue 15 for clay.", 1);
        save("queue-clay-16", "intake queue 16", "queue", "Seeded intake queue 16 for clay.", 2);
        save("queue-clay-17", "intake queue 17", "queue", "Seeded intake queue 17 for clay.", 3);
        save("queue-clay-18", "intake queue 18", "queue", "Seeded intake queue 18 for clay.", 4);
        save("queue-clay-19", "intake queue 19", "queue", "Seeded intake queue 19 for clay.", 5);
        save("queue-clay-20", "intake queue 20", "queue", "Seeded intake queue 20 for clay.", 1);
        save("queue-clay-21", "intake queue 21", "queue", "Seeded intake queue 21 for clay.", 2);
        save("queue-clay-22", "intake queue 22", "queue", "Seeded intake queue 22 for clay.", 3);
        save("queue-clay-23", "intake queue 23", "queue", "Seeded intake queue 23 for clay.", 4);
        save("queue-clay-24", "intake queue 24", "queue", "Seeded intake queue 24 for clay.", 5);
    }

    private void save(String externalId, String title, String lane, String detail, int priority) {
        service.save(new QueueCommand(externalId, title, lane, detail, true, priority));
    }
}
