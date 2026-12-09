package bench.ledger.desk.invoice;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class InvoiceSeed implements CommandLineRunner {
    private final InvoiceService service;
    private final InvoiceRepository repository;

    public InvoiceSeed(InvoiceService service, InvoiceRepository repository) {
        this.service = service;
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        if (repository.count() > 0) {
            return;
        }
        save("invoice-clay-01", "invoice row 1", "invoice", "Seeded invoice row 1 for clay.", 2);
        save("invoice-clay-02", "invoice row 2", "invoice", "Seeded invoice row 2 for clay.", 3);
        save("invoice-clay-03", "invoice row 3", "invoice", "Seeded invoice row 3 for clay.", 4);
        save("invoice-clay-04", "invoice row 4", "invoice", "Seeded invoice row 4 for clay.", 5);
        save("invoice-clay-05", "invoice row 5", "invoice", "Seeded invoice row 5 for clay.", 1);
        save("invoice-clay-06", "invoice row 6", "invoice", "Seeded invoice row 6 for clay.", 2);
        save("invoice-clay-07", "invoice row 7", "invoice", "Seeded invoice row 7 for clay.", 3);
        save("invoice-clay-08", "invoice row 8", "invoice", "Seeded invoice row 8 for clay.", 4);
        save("invoice-clay-09", "invoice row 9", "invoice", "Seeded invoice row 9 for clay.", 5);
        save("invoice-clay-10", "invoice row 10", "invoice", "Seeded invoice row 10 for clay.", 1);
        save("invoice-clay-11", "invoice row 11", "invoice", "Seeded invoice row 11 for clay.", 2);
        save("invoice-clay-12", "invoice row 12", "invoice", "Seeded invoice row 12 for clay.", 3);
        save("invoice-clay-13", "invoice row 13", "invoice", "Seeded invoice row 13 for clay.", 4);
        save("invoice-clay-14", "invoice row 14", "invoice", "Seeded invoice row 14 for clay.", 5);
        save("invoice-clay-15", "invoice row 15", "invoice", "Seeded invoice row 15 for clay.", 1);
        save("invoice-clay-16", "invoice row 16", "invoice", "Seeded invoice row 16 for clay.", 2);
        save("invoice-clay-17", "invoice row 17", "invoice", "Seeded invoice row 17 for clay.", 3);
        save("invoice-clay-18", "invoice row 18", "invoice", "Seeded invoice row 18 for clay.", 4);
        save("invoice-clay-19", "invoice row 19", "invoice", "Seeded invoice row 19 for clay.", 5);
        save("invoice-clay-20", "invoice row 20", "invoice", "Seeded invoice row 20 for clay.", 1);
        save("invoice-clay-21", "invoice row 21", "invoice", "Seeded invoice row 21 for clay.", 2);
        save("invoice-clay-22", "invoice row 22", "invoice", "Seeded invoice row 22 for clay.", 3);
        save("invoice-clay-23", "invoice row 23", "invoice", "Seeded invoice row 23 for clay.", 4);
        save("invoice-clay-24", "invoice row 24", "invoice", "Seeded invoice row 24 for clay.", 5);
    }

    private void save(String externalId, String title, String lane, String detail, int priority) {
        service.save(new InvoiceCommand(externalId, title, lane, detail, true, priority));
    }
}
