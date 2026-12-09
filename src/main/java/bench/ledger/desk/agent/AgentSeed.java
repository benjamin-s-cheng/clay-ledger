package bench.ledger.desk.agent;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class AgentSeed implements CommandLineRunner {
    private final AgentService service;
    private final AgentRepository repository;

    public AgentSeed(AgentService service, AgentRepository repository) {
        this.service = service;
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        if (repository.count() > 0) {
            return;
        }
        save("agent-clay-01", "desk agent 1", "agent", "Seeded desk agent 1 for clay.", 2);
        save("agent-clay-02", "desk agent 2", "agent", "Seeded desk agent 2 for clay.", 3);
        save("agent-clay-03", "desk agent 3", "agent", "Seeded desk agent 3 for clay.", 4);
        save("agent-clay-04", "desk agent 4", "agent", "Seeded desk agent 4 for clay.", 5);
        save("agent-clay-05", "desk agent 5", "agent", "Seeded desk agent 5 for clay.", 1);
        save("agent-clay-06", "desk agent 6", "agent", "Seeded desk agent 6 for clay.", 2);
        save("agent-clay-07", "desk agent 7", "agent", "Seeded desk agent 7 for clay.", 3);
        save("agent-clay-08", "desk agent 8", "agent", "Seeded desk agent 8 for clay.", 4);
        save("agent-clay-09", "desk agent 9", "agent", "Seeded desk agent 9 for clay.", 5);
        save("agent-clay-10", "desk agent 10", "agent", "Seeded desk agent 10 for clay.", 1);
        save("agent-clay-11", "desk agent 11", "agent", "Seeded desk agent 11 for clay.", 2);
        save("agent-clay-12", "desk agent 12", "agent", "Seeded desk agent 12 for clay.", 3);
        save("agent-clay-13", "desk agent 13", "agent", "Seeded desk agent 13 for clay.", 4);
        save("agent-clay-14", "desk agent 14", "agent", "Seeded desk agent 14 for clay.", 5);
        save("agent-clay-15", "desk agent 15", "agent", "Seeded desk agent 15 for clay.", 1);
        save("agent-clay-16", "desk agent 16", "agent", "Seeded desk agent 16 for clay.", 2);
        save("agent-clay-17", "desk agent 17", "agent", "Seeded desk agent 17 for clay.", 3);
        save("agent-clay-18", "desk agent 18", "agent", "Seeded desk agent 18 for clay.", 4);
        save("agent-clay-19", "desk agent 19", "agent", "Seeded desk agent 19 for clay.", 5);
        save("agent-clay-20", "desk agent 20", "agent", "Seeded desk agent 20 for clay.", 1);
        save("agent-clay-21", "desk agent 21", "agent", "Seeded desk agent 21 for clay.", 2);
        save("agent-clay-22", "desk agent 22", "agent", "Seeded desk agent 22 for clay.", 3);
        save("agent-clay-23", "desk agent 23", "agent", "Seeded desk agent 23 for clay.", 4);
        save("agent-clay-24", "desk agent 24", "agent", "Seeded desk agent 24 for clay.", 5);
    }

    private void save(String externalId, String title, String lane, String detail, int priority) {
        service.save(new AgentCommand(externalId, title, lane, detail, true, priority));
    }
}
