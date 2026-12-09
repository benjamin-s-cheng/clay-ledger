package bench.ledger.desk.contact;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class ContactSeed implements CommandLineRunner {
    private final ContactService service;
    private final ContactRepository repository;

    public ContactSeed(ContactService service, ContactRepository repository) {
        this.service = service;
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        if (repository.count() > 0) {
            return;
        }
        save("contact-clay-01", "contact card 1", "contact", "Seeded contact card 1 for clay.", 2);
        save("contact-clay-02", "contact card 2", "contact", "Seeded contact card 2 for clay.", 3);
        save("contact-clay-03", "contact card 3", "contact", "Seeded contact card 3 for clay.", 4);
        save("contact-clay-04", "contact card 4", "contact", "Seeded contact card 4 for clay.", 5);
        save("contact-clay-05", "contact card 5", "contact", "Seeded contact card 5 for clay.", 1);
        save("contact-clay-06", "contact card 6", "contact", "Seeded contact card 6 for clay.", 2);
        save("contact-clay-07", "contact card 7", "contact", "Seeded contact card 7 for clay.", 3);
        save("contact-clay-08", "contact card 8", "contact", "Seeded contact card 8 for clay.", 4);
        save("contact-clay-09", "contact card 9", "contact", "Seeded contact card 9 for clay.", 5);
        save("contact-clay-10", "contact card 10", "contact", "Seeded contact card 10 for clay.", 1);
        save("contact-clay-11", "contact card 11", "contact", "Seeded contact card 11 for clay.", 2);
        save("contact-clay-12", "contact card 12", "contact", "Seeded contact card 12 for clay.", 3);
        save("contact-clay-13", "contact card 13", "contact", "Seeded contact card 13 for clay.", 4);
        save("contact-clay-14", "contact card 14", "contact", "Seeded contact card 14 for clay.", 5);
        save("contact-clay-15", "contact card 15", "contact", "Seeded contact card 15 for clay.", 1);
        save("contact-clay-16", "contact card 16", "contact", "Seeded contact card 16 for clay.", 2);
        save("contact-clay-17", "contact card 17", "contact", "Seeded contact card 17 for clay.", 3);
        save("contact-clay-18", "contact card 18", "contact", "Seeded contact card 18 for clay.", 4);
        save("contact-clay-19", "contact card 19", "contact", "Seeded contact card 19 for clay.", 5);
        save("contact-clay-20", "contact card 20", "contact", "Seeded contact card 20 for clay.", 1);
        save("contact-clay-21", "contact card 21", "contact", "Seeded contact card 21 for clay.", 2);
        save("contact-clay-22", "contact card 22", "contact", "Seeded contact card 22 for clay.", 3);
        save("contact-clay-23", "contact card 23", "contact", "Seeded contact card 23 for clay.", 4);
        save("contact-clay-24", "contact card 24", "contact", "Seeded contact card 24 for clay.", 5);
    }

    private void save(String externalId, String title, String lane, String detail, int priority) {
        service.save(new ContactCommand(externalId, title, lane, detail, true, priority));
    }
}
