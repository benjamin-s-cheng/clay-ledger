package bench.ledger.desk.memory;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class MemorySeed implements CommandLineRunner {
    private final MemoryService service;
    private final MemoryRepository repository;

    public MemorySeed(MemoryService service, MemoryRepository repository) {
        this.service = service;
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        if (repository.count() > 0) {
            return;
        }
        save("memory-clay-01", "memory edge 1", "memory", "Seeded memory edge 1 for clay.", 2);
        save("memory-clay-02", "memory edge 2", "memory", "Seeded memory edge 2 for clay.", 3);
        save("memory-clay-03", "memory edge 3", "memory", "Seeded memory edge 3 for clay.", 4);
        save("memory-clay-04", "memory edge 4", "memory", "Seeded memory edge 4 for clay.", 5);
        save("memory-clay-05", "memory edge 5", "memory", "Seeded memory edge 5 for clay.", 1);
        save("memory-clay-06", "memory edge 6", "memory", "Seeded memory edge 6 for clay.", 2);
        save("memory-clay-07", "memory edge 7", "memory", "Seeded memory edge 7 for clay.", 3);
        save("memory-clay-08", "memory edge 8", "memory", "Seeded memory edge 8 for clay.", 4);
        save("memory-clay-09", "memory edge 9", "memory", "Seeded memory edge 9 for clay.", 5);
        save("memory-clay-10", "memory edge 10", "memory", "Seeded memory edge 10 for clay.", 1);
        save("memory-clay-11", "memory edge 11", "memory", "Seeded memory edge 11 for clay.", 2);
        save("memory-clay-12", "memory edge 12", "memory", "Seeded memory edge 12 for clay.", 3);
        save("memory-clay-13", "memory edge 13", "memory", "Seeded memory edge 13 for clay.", 4);
        save("memory-clay-14", "memory edge 14", "memory", "Seeded memory edge 14 for clay.", 5);
        save("memory-clay-15", "memory edge 15", "memory", "Seeded memory edge 15 for clay.", 1);
        save("memory-clay-16", "memory edge 16", "memory", "Seeded memory edge 16 for clay.", 2);
        save("memory-clay-17", "memory edge 17", "memory", "Seeded memory edge 17 for clay.", 3);
        save("memory-clay-18", "memory edge 18", "memory", "Seeded memory edge 18 for clay.", 4);
        save("memory-clay-19", "memory edge 19", "memory", "Seeded memory edge 19 for clay.", 5);
        save("memory-clay-20", "memory edge 20", "memory", "Seeded memory edge 20 for clay.", 1);
        save("memory-clay-21", "memory edge 21", "memory", "Seeded memory edge 21 for clay.", 2);
        save("memory-clay-22", "memory edge 22", "memory", "Seeded memory edge 22 for clay.", 3);
        save("memory-clay-23", "memory edge 23", "memory", "Seeded memory edge 23 for clay.", 4);
        save("memory-clay-24", "memory edge 24", "memory", "Seeded memory edge 24 for clay.", 5);
    }

    private void save(String externalId, String title, String lane, String detail, int priority) {
        service.save(new MemoryCommand(externalId, title, lane, detail, true, priority));
    }
}
