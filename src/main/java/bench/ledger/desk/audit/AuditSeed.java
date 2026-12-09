package bench.ledger.desk.audit;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class AuditSeed implements CommandLineRunner {
    private final AuditService service;
    private final AuditRepository repository;

    public AuditSeed(AuditService service, AuditRepository repository) {
        this.service = service;
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        if (repository.count() > 0) {
            return;
        }
        save("audit-clay-01", "audit event 1", "audit", "Seeded audit event 1 for clay.", 2);
        save("audit-clay-02", "audit event 2", "audit", "Seeded audit event 2 for clay.", 3);
        save("audit-clay-03", "audit event 3", "audit", "Seeded audit event 3 for clay.", 4);
        save("audit-clay-04", "audit event 4", "audit", "Seeded audit event 4 for clay.", 5);
        save("audit-clay-05", "audit event 5", "audit", "Seeded audit event 5 for clay.", 1);
        save("audit-clay-06", "audit event 6", "audit", "Seeded audit event 6 for clay.", 2);
        save("audit-clay-07", "audit event 7", "audit", "Seeded audit event 7 for clay.", 3);
        save("audit-clay-08", "audit event 8", "audit", "Seeded audit event 8 for clay.", 4);
        save("audit-clay-09", "audit event 9", "audit", "Seeded audit event 9 for clay.", 5);
        save("audit-clay-10", "audit event 10", "audit", "Seeded audit event 10 for clay.", 1);
        save("audit-clay-11", "audit event 11", "audit", "Seeded audit event 11 for clay.", 2);
        save("audit-clay-12", "audit event 12", "audit", "Seeded audit event 12 for clay.", 3);
        save("audit-clay-13", "audit event 13", "audit", "Seeded audit event 13 for clay.", 4);
        save("audit-clay-14", "audit event 14", "audit", "Seeded audit event 14 for clay.", 5);
        save("audit-clay-15", "audit event 15", "audit", "Seeded audit event 15 for clay.", 1);
        save("audit-clay-16", "audit event 16", "audit", "Seeded audit event 16 for clay.", 2);
        save("audit-clay-17", "audit event 17", "audit", "Seeded audit event 17 for clay.", 3);
        save("audit-clay-18", "audit event 18", "audit", "Seeded audit event 18 for clay.", 4);
        save("audit-clay-19", "audit event 19", "audit", "Seeded audit event 19 for clay.", 5);
        save("audit-clay-20", "audit event 20", "audit", "Seeded audit event 20 for clay.", 1);
        save("audit-clay-21", "audit event 21", "audit", "Seeded audit event 21 for clay.", 2);
        save("audit-clay-22", "audit event 22", "audit", "Seeded audit event 22 for clay.", 3);
        save("audit-clay-23", "audit event 23", "audit", "Seeded audit event 23 for clay.", 4);
        save("audit-clay-24", "audit event 24", "audit", "Seeded audit event 24 for clay.", 5);
    }

    private void save(String externalId, String title, String lane, String detail, int priority) {
        service.save(new AuditCommand(externalId, title, lane, detail, true, priority));
    }
}
