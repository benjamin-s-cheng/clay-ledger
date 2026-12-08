package bench.ledger.intake;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

public final class Ledger {
    private Ledger() {}

    public record Reply(String intent, String reply) {}

    public static Reply handle(String text) {
        String intent = classify(text);
        String reply = switch (intent) {
            case "billing" -> "I can look up the invoice. I can't promise a refund from this desk.";
            case "access" -> "I'll send a reset link to the address on the account. I won't ask for the password.";
            case "outage" -> "The intake queue is slow. I'll note the ticket and check again in fifteen minutes.";
            default -> "I can help with an invoice, a locked login, or a slow queue. Say which.";
        };
        return new Reply(intent, reply);
    }

    static String classify(String text) {
        Set<String> tokens = new HashSet<>(Arrays.asList(words(text)));
        int billing = hits(tokens, List.of("invoice", "charge", "charged", "refund", "receipt"));
        int access = hits(tokens, List.of("login", "password", "locked", "reset"));
        int outage = hits(tokens, List.of("down", "outage", "timeout", "queue"));
        if (billing >= access && billing >= outage && billing > 0) return "billing";
        if (access >= outage && access > 0) return "access";
        if (outage > 0) return "outage";
        return "other";
    }

    private static int hits(Set<String> tokens, List<String> cues) {
        int count = 0;
        for (String cue : cues) {
            if (tokens.contains(cue)) count++;
        }
        return count;
    }

    private static String[] words(String text) {
        if (text == null) return new String[0];
        String[] raw = text.toLowerCase(Locale.ROOT).split("[^a-z0-9]+");
        return Arrays.stream(raw).filter(word -> !word.isBlank()).toArray(String[]::new);
    }
}
