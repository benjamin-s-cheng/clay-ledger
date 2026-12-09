package bench.ledger.desk.webhook;

import org.springframework.stereotype.Component;

@Component
public class WebhookMapper {
    public WebhookView toView(WebhookEntity row, String note) {
        return new WebhookView(
                row.getExternalId(),
                row.getTitle(),
                row.getLane(),
                row.getDetail(),
                row.getOpenItem(),
                row.getPriority(),
                note);
    }
}
