package bench.ledger.desk.shift;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class ShiftSeed implements CommandLineRunner {
    private final ShiftService service;
    private final ShiftRepository repository;

    public ShiftSeed(ShiftService service, ShiftRepository repository) {
        this.service = service;
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        if (repository.count() > 0) {
            return;
        }
        save("shift-clay-01", "on-call shift 1", "shift", "Seeded on-call shift 1 for clay.", 2);
        save("shift-clay-02", "on-call shift 2", "shift", "Seeded on-call shift 2 for clay.", 3);
        save("shift-clay-03", "on-call shift 3", "shift", "Seeded on-call shift 3 for clay.", 4);
        save("shift-clay-04", "on-call shift 4", "shift", "Seeded on-call shift 4 for clay.", 5);
        save("shift-clay-05", "on-call shift 5", "shift", "Seeded on-call shift 5 for clay.", 1);
        save("shift-clay-06", "on-call shift 6", "shift", "Seeded on-call shift 6 for clay.", 2);
        save("shift-clay-07", "on-call shift 7", "shift", "Seeded on-call shift 7 for clay.", 3);
        save("shift-clay-08", "on-call shift 8", "shift", "Seeded on-call shift 8 for clay.", 4);
        save("shift-clay-09", "on-call shift 9", "shift", "Seeded on-call shift 9 for clay.", 5);
        save("shift-clay-10", "on-call shift 10", "shift", "Seeded on-call shift 10 for clay.", 1);
        save("shift-clay-11", "on-call shift 11", "shift", "Seeded on-call shift 11 for clay.", 2);
        save("shift-clay-12", "on-call shift 12", "shift", "Seeded on-call shift 12 for clay.", 3);
        save("shift-clay-13", "on-call shift 13", "shift", "Seeded on-call shift 13 for clay.", 4);
        save("shift-clay-14", "on-call shift 14", "shift", "Seeded on-call shift 14 for clay.", 5);
        save("shift-clay-15", "on-call shift 15", "shift", "Seeded on-call shift 15 for clay.", 1);
        save("shift-clay-16", "on-call shift 16", "shift", "Seeded on-call shift 16 for clay.", 2);
        save("shift-clay-17", "on-call shift 17", "shift", "Seeded on-call shift 17 for clay.", 3);
        save("shift-clay-18", "on-call shift 18", "shift", "Seeded on-call shift 18 for clay.", 4);
        save("shift-clay-19", "on-call shift 19", "shift", "Seeded on-call shift 19 for clay.", 5);
        save("shift-clay-20", "on-call shift 20", "shift", "Seeded on-call shift 20 for clay.", 1);
        save("shift-clay-21", "on-call shift 21", "shift", "Seeded on-call shift 21 for clay.", 2);
        save("shift-clay-22", "on-call shift 22", "shift", "Seeded on-call shift 22 for clay.", 3);
        save("shift-clay-23", "on-call shift 23", "shift", "Seeded on-call shift 23 for clay.", 4);
        save("shift-clay-24", "on-call shift 24", "shift", "Seeded on-call shift 24 for clay.", 5);
    }

    private void save(String externalId, String title, String lane, String detail, int priority) {
        service.save(new ShiftCommand(externalId, title, lane, detail, true, priority));
    }
}
