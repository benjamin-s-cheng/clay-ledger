package bench.ledger.desk.customer;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class CustomerSeed implements CommandLineRunner {
    private final CustomerService service;
    private final CustomerRepository repository;

    public CustomerSeed(CustomerService service, CustomerRepository repository) {
        this.service = service;
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        if (repository.count() > 0) {
            return;
        }
        save("customer-clay-01", "shop customer 1", "customer", "Seeded shop customer 1 for clay.", 2);
        save("customer-clay-02", "shop customer 2", "customer", "Seeded shop customer 2 for clay.", 3);
        save("customer-clay-03", "shop customer 3", "customer", "Seeded shop customer 3 for clay.", 4);
        save("customer-clay-04", "shop customer 4", "customer", "Seeded shop customer 4 for clay.", 5);
        save("customer-clay-05", "shop customer 5", "customer", "Seeded shop customer 5 for clay.", 1);
        save("customer-clay-06", "shop customer 6", "customer", "Seeded shop customer 6 for clay.", 2);
        save("customer-clay-07", "shop customer 7", "customer", "Seeded shop customer 7 for clay.", 3);
        save("customer-clay-08", "shop customer 8", "customer", "Seeded shop customer 8 for clay.", 4);
        save("customer-clay-09", "shop customer 9", "customer", "Seeded shop customer 9 for clay.", 5);
        save("customer-clay-10", "shop customer 10", "customer", "Seeded shop customer 10 for clay.", 1);
        save("customer-clay-11", "shop customer 11", "customer", "Seeded shop customer 11 for clay.", 2);
        save("customer-clay-12", "shop customer 12", "customer", "Seeded shop customer 12 for clay.", 3);
        save("customer-clay-13", "shop customer 13", "customer", "Seeded shop customer 13 for clay.", 4);
        save("customer-clay-14", "shop customer 14", "customer", "Seeded shop customer 14 for clay.", 5);
        save("customer-clay-15", "shop customer 15", "customer", "Seeded shop customer 15 for clay.", 1);
        save("customer-clay-16", "shop customer 16", "customer", "Seeded shop customer 16 for clay.", 2);
        save("customer-clay-17", "shop customer 17", "customer", "Seeded shop customer 17 for clay.", 3);
        save("customer-clay-18", "shop customer 18", "customer", "Seeded shop customer 18 for clay.", 4);
        save("customer-clay-19", "shop customer 19", "customer", "Seeded shop customer 19 for clay.", 5);
        save("customer-clay-20", "shop customer 20", "customer", "Seeded shop customer 20 for clay.", 1);
        save("customer-clay-21", "shop customer 21", "customer", "Seeded shop customer 21 for clay.", 2);
        save("customer-clay-22", "shop customer 22", "customer", "Seeded shop customer 22 for clay.", 3);
        save("customer-clay-23", "shop customer 23", "customer", "Seeded shop customer 23 for clay.", 4);
        save("customer-clay-24", "shop customer 24", "customer", "Seeded shop customer 24 for clay.", 5);
    }

    private void save(String externalId, String title, String lane, String detail, int priority) {
        service.save(new CustomerCommand(externalId, title, lane, detail, true, priority));
    }
}
