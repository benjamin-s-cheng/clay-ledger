package bench.ledger.desk.macro;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class MacroSeed implements CommandLineRunner {
    private final MacroService service;
    private final MacroRepository repository;

    public MacroSeed(MacroService service, MacroRepository repository) {
        this.service = service;
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        if (repository.count() > 0) {
            return;
        }
        save("macro-clay-01", "reply macro 1", "macro", "Seeded reply macro 1 for clay.", 2);
        save("macro-clay-02", "reply macro 2", "macro", "Seeded reply macro 2 for clay.", 3);
        save("macro-clay-03", "reply macro 3", "macro", "Seeded reply macro 3 for clay.", 4);
        save("macro-clay-04", "reply macro 4", "macro", "Seeded reply macro 4 for clay.", 5);
        save("macro-clay-05", "reply macro 5", "macro", "Seeded reply macro 5 for clay.", 1);
        save("macro-clay-06", "reply macro 6", "macro", "Seeded reply macro 6 for clay.", 2);
        save("macro-clay-07", "reply macro 7", "macro", "Seeded reply macro 7 for clay.", 3);
        save("macro-clay-08", "reply macro 8", "macro", "Seeded reply macro 8 for clay.", 4);
        save("macro-clay-09", "reply macro 9", "macro", "Seeded reply macro 9 for clay.", 5);
        save("macro-clay-10", "reply macro 10", "macro", "Seeded reply macro 10 for clay.", 1);
        save("macro-clay-11", "reply macro 11", "macro", "Seeded reply macro 11 for clay.", 2);
        save("macro-clay-12", "reply macro 12", "macro", "Seeded reply macro 12 for clay.", 3);
        save("macro-clay-13", "reply macro 13", "macro", "Seeded reply macro 13 for clay.", 4);
        save("macro-clay-14", "reply macro 14", "macro", "Seeded reply macro 14 for clay.", 5);
        save("macro-clay-15", "reply macro 15", "macro", "Seeded reply macro 15 for clay.", 1);
        save("macro-clay-16", "reply macro 16", "macro", "Seeded reply macro 16 for clay.", 2);
        save("macro-clay-17", "reply macro 17", "macro", "Seeded reply macro 17 for clay.", 3);
        save("macro-clay-18", "reply macro 18", "macro", "Seeded reply macro 18 for clay.", 4);
        save("macro-clay-19", "reply macro 19", "macro", "Seeded reply macro 19 for clay.", 5);
        save("macro-clay-20", "reply macro 20", "macro", "Seeded reply macro 20 for clay.", 1);
        save("macro-clay-21", "reply macro 21", "macro", "Seeded reply macro 21 for clay.", 2);
        save("macro-clay-22", "reply macro 22", "macro", "Seeded reply macro 22 for clay.", 3);
        save("macro-clay-23", "reply macro 23", "macro", "Seeded reply macro 23 for clay.", 4);
        save("macro-clay-24", "reply macro 24", "macro", "Seeded reply macro 24 for clay.", 5);
    }

    private void save(String externalId, String title, String lane, String detail, int priority) {
        service.save(new MacroCommand(externalId, title, lane, detail, true, priority));
    }
}
