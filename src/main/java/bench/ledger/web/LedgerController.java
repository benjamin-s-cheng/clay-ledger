package bench.ledger.web;

import bench.ledger.intake.Ledger;
import java.util.Map;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
public class LedgerController {
    @GetMapping("/health")
    public Map<String, Object> health() {
        return Map.of("ok", true, "service", "clay-ledger");
    }

    @PostMapping("/intake")
    public ResponseEntity<?> intake(@RequestBody Map<String, String> body) {
        String text = body.getOrDefault("text", "").trim();
        if (text.isEmpty()) {
            return ResponseEntity.badRequest().body(Map.of("error", "text is required"));
        }
        Ledger.Reply reply = Ledger.handle(text);
        return ResponseEntity.ok(Map.of("intent", reply.intent(), "reply", reply.reply()));
    }
}
