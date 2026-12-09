package bench.ledger.desk.citation;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class CitationSeed implements CommandLineRunner {
    private final CitationService service;
    private final CitationRepository repository;

    public CitationSeed(CitationService service, CitationRepository repository) {
        this.service = service;
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        if (repository.count() > 0) {
            return;
        }
        save("citation-clay-01", "source citation 1", "citation", "Seeded source citation 1 for clay.", 2);
        save("citation-clay-02", "source citation 2", "citation", "Seeded source citation 2 for clay.", 3);
        save("citation-clay-03", "source citation 3", "citation", "Seeded source citation 3 for clay.", 4);
        save("citation-clay-04", "source citation 4", "citation", "Seeded source citation 4 for clay.", 5);
        save("citation-clay-05", "source citation 5", "citation", "Seeded source citation 5 for clay.", 1);
        save("citation-clay-06", "source citation 6", "citation", "Seeded source citation 6 for clay.", 2);
        save("citation-clay-07", "source citation 7", "citation", "Seeded source citation 7 for clay.", 3);
        save("citation-clay-08", "source citation 8", "citation", "Seeded source citation 8 for clay.", 4);
        save("citation-clay-09", "source citation 9", "citation", "Seeded source citation 9 for clay.", 5);
        save("citation-clay-10", "source citation 10", "citation", "Seeded source citation 10 for clay.", 1);
        save("citation-clay-11", "source citation 11", "citation", "Seeded source citation 11 for clay.", 2);
        save("citation-clay-12", "source citation 12", "citation", "Seeded source citation 12 for clay.", 3);
        save("citation-clay-13", "source citation 13", "citation", "Seeded source citation 13 for clay.", 4);
        save("citation-clay-14", "source citation 14", "citation", "Seeded source citation 14 for clay.", 5);
        save("citation-clay-15", "source citation 15", "citation", "Seeded source citation 15 for clay.", 1);
        save("citation-clay-16", "source citation 16", "citation", "Seeded source citation 16 for clay.", 2);
        save("citation-clay-17", "source citation 17", "citation", "Seeded source citation 17 for clay.", 3);
        save("citation-clay-18", "source citation 18", "citation", "Seeded source citation 18 for clay.", 4);
        save("citation-clay-19", "source citation 19", "citation", "Seeded source citation 19 for clay.", 5);
        save("citation-clay-20", "source citation 20", "citation", "Seeded source citation 20 for clay.", 1);
        save("citation-clay-21", "source citation 21", "citation", "Seeded source citation 21 for clay.", 2);
        save("citation-clay-22", "source citation 22", "citation", "Seeded source citation 22 for clay.", 3);
        save("citation-clay-23", "source citation 23", "citation", "Seeded source citation 23 for clay.", 4);
        save("citation-clay-24", "source citation 24", "citation", "Seeded source citation 24 for clay.", 5);
    }

    private void save(String externalId, String title, String lane, String detail, int priority) {
        service.save(new CitationCommand(externalId, title, lane, detail, true, priority));
    }
}
