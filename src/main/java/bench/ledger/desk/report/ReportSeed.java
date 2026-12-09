package bench.ledger.desk.report;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class ReportSeed implements CommandLineRunner {
    private final ReportService service;
    private final ReportRepository repository;

    public ReportSeed(ReportService service, ReportRepository repository) {
        this.service = service;
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        if (repository.count() > 0) {
            return;
        }
        save("report-clay-01", "daily report 1", "report", "Seeded daily report 1 for clay.", 2);
        save("report-clay-02", "daily report 2", "report", "Seeded daily report 2 for clay.", 3);
        save("report-clay-03", "daily report 3", "report", "Seeded daily report 3 for clay.", 4);
        save("report-clay-04", "daily report 4", "report", "Seeded daily report 4 for clay.", 5);
        save("report-clay-05", "daily report 5", "report", "Seeded daily report 5 for clay.", 1);
        save("report-clay-06", "daily report 6", "report", "Seeded daily report 6 for clay.", 2);
        save("report-clay-07", "daily report 7", "report", "Seeded daily report 7 for clay.", 3);
        save("report-clay-08", "daily report 8", "report", "Seeded daily report 8 for clay.", 4);
        save("report-clay-09", "daily report 9", "report", "Seeded daily report 9 for clay.", 5);
        save("report-clay-10", "daily report 10", "report", "Seeded daily report 10 for clay.", 1);
        save("report-clay-11", "daily report 11", "report", "Seeded daily report 11 for clay.", 2);
        save("report-clay-12", "daily report 12", "report", "Seeded daily report 12 for clay.", 3);
        save("report-clay-13", "daily report 13", "report", "Seeded daily report 13 for clay.", 4);
        save("report-clay-14", "daily report 14", "report", "Seeded daily report 14 for clay.", 5);
        save("report-clay-15", "daily report 15", "report", "Seeded daily report 15 for clay.", 1);
        save("report-clay-16", "daily report 16", "report", "Seeded daily report 16 for clay.", 2);
        save("report-clay-17", "daily report 17", "report", "Seeded daily report 17 for clay.", 3);
        save("report-clay-18", "daily report 18", "report", "Seeded daily report 18 for clay.", 4);
        save("report-clay-19", "daily report 19", "report", "Seeded daily report 19 for clay.", 5);
        save("report-clay-20", "daily report 20", "report", "Seeded daily report 20 for clay.", 1);
        save("report-clay-21", "daily report 21", "report", "Seeded daily report 21 for clay.", 2);
        save("report-clay-22", "daily report 22", "report", "Seeded daily report 22 for clay.", 3);
        save("report-clay-23", "daily report 23", "report", "Seeded daily report 23 for clay.", 4);
        save("report-clay-24", "daily report 24", "report", "Seeded daily report 24 for clay.", 5);
    }

    private void save(String externalId, String title, String lane, String detail, int priority) {
        service.save(new ReportCommand(externalId, title, lane, detail, true, priority));
    }
}
