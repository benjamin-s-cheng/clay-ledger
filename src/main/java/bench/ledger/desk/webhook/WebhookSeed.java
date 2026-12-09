package bench.ledger.desk.webhook;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class WebhookSeed implements CommandLineRunner {
    private final WebhookService service;
    private final WebhookRepository repository;

    public WebhookSeed(WebhookService service, WebhookRepository repository) {
        this.service = service;
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        if (repository.count() > 0) {
            return;
        }
        save("webhook-clay-01", "webhook delivery 1", "webhook", "Seeded webhook delivery 1 for clay.", 2);
        save("webhook-clay-02", "webhook delivery 2", "webhook", "Seeded webhook delivery 2 for clay.", 3);
        save("webhook-clay-03", "webhook delivery 3", "webhook", "Seeded webhook delivery 3 for clay.", 4);
        save("webhook-clay-04", "webhook delivery 4", "webhook", "Seeded webhook delivery 4 for clay.", 5);
        save("webhook-clay-05", "webhook delivery 5", "webhook", "Seeded webhook delivery 5 for clay.", 1);
        save("webhook-clay-06", "webhook delivery 6", "webhook", "Seeded webhook delivery 6 for clay.", 2);
        save("webhook-clay-07", "webhook delivery 7", "webhook", "Seeded webhook delivery 7 for clay.", 3);
        save("webhook-clay-08", "webhook delivery 8", "webhook", "Seeded webhook delivery 8 for clay.", 4);
        save("webhook-clay-09", "webhook delivery 9", "webhook", "Seeded webhook delivery 9 for clay.", 5);
        save("webhook-clay-10", "webhook delivery 10", "webhook", "Seeded webhook delivery 10 for clay.", 1);
        save("webhook-clay-11", "webhook delivery 11", "webhook", "Seeded webhook delivery 11 for clay.", 2);
        save("webhook-clay-12", "webhook delivery 12", "webhook", "Seeded webhook delivery 12 for clay.", 3);
        save("webhook-clay-13", "webhook delivery 13", "webhook", "Seeded webhook delivery 13 for clay.", 4);
        save("webhook-clay-14", "webhook delivery 14", "webhook", "Seeded webhook delivery 14 for clay.", 5);
        save("webhook-clay-15", "webhook delivery 15", "webhook", "Seeded webhook delivery 15 for clay.", 1);
        save("webhook-clay-16", "webhook delivery 16", "webhook", "Seeded webhook delivery 16 for clay.", 2);
        save("webhook-clay-17", "webhook delivery 17", "webhook", "Seeded webhook delivery 17 for clay.", 3);
        save("webhook-clay-18", "webhook delivery 18", "webhook", "Seeded webhook delivery 18 for clay.", 4);
        save("webhook-clay-19", "webhook delivery 19", "webhook", "Seeded webhook delivery 19 for clay.", 5);
        save("webhook-clay-20", "webhook delivery 20", "webhook", "Seeded webhook delivery 20 for clay.", 1);
        save("webhook-clay-21", "webhook delivery 21", "webhook", "Seeded webhook delivery 21 for clay.", 2);
        save("webhook-clay-22", "webhook delivery 22", "webhook", "Seeded webhook delivery 22 for clay.", 3);
        save("webhook-clay-23", "webhook delivery 23", "webhook", "Seeded webhook delivery 23 for clay.", 4);
        save("webhook-clay-24", "webhook delivery 24", "webhook", "Seeded webhook delivery 24 for clay.", 5);
    }

    private void save(String externalId, String title, String lane, String detail, int priority) {
        service.save(new WebhookCommand(externalId, title, lane, detail, true, priority));
    }
}
