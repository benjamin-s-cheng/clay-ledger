package bench.ledger.intake;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LedgerTest {
    @Test
    void invoiceDoesNotPromiseARefund() {
        Ledger.Reply reply = Ledger.handle("the invoice INV-2041 looks wrong");
        assertTrue(reply.intent().equals("billing"));
        assertTrue(reply.reply().contains("can't promise a refund"));
    }
}
