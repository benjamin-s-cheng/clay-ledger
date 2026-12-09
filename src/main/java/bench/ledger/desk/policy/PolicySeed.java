package bench.ledger.desk.policy;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class PolicySeed implements CommandLineRunner {
    private final PolicyService service;
    private final PolicyRepository repository;

    public PolicySeed(PolicyService service, PolicyRepository repository) {
        this.service = service;
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        if (repository.count() > 0) {
            return;
        }
        save("policy-clay-01", "policy clause 1", "policy", "Seeded policy clause 1 for clay.", 2);
        save("policy-clay-02", "policy clause 2", "policy", "Seeded policy clause 2 for clay.", 3);
        save("policy-clay-03", "policy clause 3", "policy", "Seeded policy clause 3 for clay.", 4);
        save("policy-clay-04", "policy clause 4", "policy", "Seeded policy clause 4 for clay.", 5);
        save("policy-clay-05", "policy clause 5", "policy", "Seeded policy clause 5 for clay.", 1);
        save("policy-clay-06", "policy clause 6", "policy", "Seeded policy clause 6 for clay.", 2);
        save("policy-clay-07", "policy clause 7", "policy", "Seeded policy clause 7 for clay.", 3);
        save("policy-clay-08", "policy clause 8", "policy", "Seeded policy clause 8 for clay.", 4);
        save("policy-clay-09", "policy clause 9", "policy", "Seeded policy clause 9 for clay.", 5);
        save("policy-clay-10", "policy clause 10", "policy", "Seeded policy clause 10 for clay.", 1);
        save("policy-clay-11", "policy clause 11", "policy", "Seeded policy clause 11 for clay.", 2);
        save("policy-clay-12", "policy clause 12", "policy", "Seeded policy clause 12 for clay.", 3);
        save("policy-clay-13", "policy clause 13", "policy", "Seeded policy clause 13 for clay.", 4);
        save("policy-clay-14", "policy clause 14", "policy", "Seeded policy clause 14 for clay.", 5);
        save("policy-clay-15", "policy clause 15", "policy", "Seeded policy clause 15 for clay.", 1);
        save("policy-clay-16", "policy clause 16", "policy", "Seeded policy clause 16 for clay.", 2);
        save("policy-clay-17", "policy clause 17", "policy", "Seeded policy clause 17 for clay.", 3);
        save("policy-clay-18", "policy clause 18", "policy", "Seeded policy clause 18 for clay.", 4);
        save("policy-clay-19", "policy clause 19", "policy", "Seeded policy clause 19 for clay.", 5);
        save("policy-clay-20", "policy clause 20", "policy", "Seeded policy clause 20 for clay.", 1);
        save("policy-clay-21", "policy clause 21", "policy", "Seeded policy clause 21 for clay.", 2);
        save("policy-clay-22", "policy clause 22", "policy", "Seeded policy clause 22 for clay.", 3);
        save("policy-clay-23", "policy clause 23", "policy", "Seeded policy clause 23 for clay.", 4);
        save("policy-clay-24", "policy clause 24", "policy", "Seeded policy clause 24 for clay.", 5);
    }

    private void save(String externalId, String title, String lane, String detail, int priority) {
        service.save(new PolicyCommand(externalId, title, lane, detail, true, priority));
    }
}
