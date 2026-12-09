package bench.ledger.desk.attachment;

public record AttachmentView(
        String externalId,
        String title,
        String lane,
        String detail,
        boolean openItem,
        int priority,
        String note) {
}
