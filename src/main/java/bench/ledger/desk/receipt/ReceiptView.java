package bench.ledger.desk.receipt;

public record ReceiptView(
        String externalId,
        String title,
        String lane,
        String detail,
        boolean openItem,
        int priority,
        String note) {
}
