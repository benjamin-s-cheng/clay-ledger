package bench.ledger.desk.ticket;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class TicketSeed implements CommandLineRunner {
    private final TicketService service;
    private final TicketRepository repository;

    public TicketSeed(TicketService service, TicketRepository repository) {
        this.service = service;
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        if (repository.count() > 0) {
            return;
        }
        save("ticket-clay-01", "desk ticket 1", "ticket", "Seeded desk ticket 1 for clay.", 2);
        save("ticket-clay-02", "desk ticket 2", "ticket", "Seeded desk ticket 2 for clay.", 3);
        save("ticket-clay-03", "desk ticket 3", "ticket", "Seeded desk ticket 3 for clay.", 4);
        save("ticket-clay-04", "desk ticket 4", "ticket", "Seeded desk ticket 4 for clay.", 5);
        save("ticket-clay-05", "desk ticket 5", "ticket", "Seeded desk ticket 5 for clay.", 1);
        save("ticket-clay-06", "desk ticket 6", "ticket", "Seeded desk ticket 6 for clay.", 2);
        save("ticket-clay-07", "desk ticket 7", "ticket", "Seeded desk ticket 7 for clay.", 3);
        save("ticket-clay-08", "desk ticket 8", "ticket", "Seeded desk ticket 8 for clay.", 4);
        save("ticket-clay-09", "desk ticket 9", "ticket", "Seeded desk ticket 9 for clay.", 5);
        save("ticket-clay-10", "desk ticket 10", "ticket", "Seeded desk ticket 10 for clay.", 1);
        save("ticket-clay-11", "desk ticket 11", "ticket", "Seeded desk ticket 11 for clay.", 2);
        save("ticket-clay-12", "desk ticket 12", "ticket", "Seeded desk ticket 12 for clay.", 3);
        save("ticket-clay-13", "desk ticket 13", "ticket", "Seeded desk ticket 13 for clay.", 4);
        save("ticket-clay-14", "desk ticket 14", "ticket", "Seeded desk ticket 14 for clay.", 5);
        save("ticket-clay-15", "desk ticket 15", "ticket", "Seeded desk ticket 15 for clay.", 1);
        save("ticket-clay-16", "desk ticket 16", "ticket", "Seeded desk ticket 16 for clay.", 2);
        save("ticket-clay-17", "desk ticket 17", "ticket", "Seeded desk ticket 17 for clay.", 3);
        save("ticket-clay-18", "desk ticket 18", "ticket", "Seeded desk ticket 18 for clay.", 4);
        save("ticket-clay-19", "desk ticket 19", "ticket", "Seeded desk ticket 19 for clay.", 5);
        save("ticket-clay-20", "desk ticket 20", "ticket", "Seeded desk ticket 20 for clay.", 1);
        save("ticket-clay-21", "desk ticket 21", "ticket", "Seeded desk ticket 21 for clay.", 2);
        save("ticket-clay-22", "desk ticket 22", "ticket", "Seeded desk ticket 22 for clay.", 3);
        save("ticket-clay-23", "desk ticket 23", "ticket", "Seeded desk ticket 23 for clay.", 4);
        save("ticket-clay-24", "desk ticket 24", "ticket", "Seeded desk ticket 24 for clay.", 5);
    }

    private void save(String externalId, String title, String lane, String detail, int priority) {
        service.save(new TicketCommand(externalId, title, lane, detail, true, priority));
    }
}
