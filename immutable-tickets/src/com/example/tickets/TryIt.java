import com.example.tickets.IncidentTicket;
import com.example.tickets.TicketService;

import java.util.List;

/**
 * Starter demo that shows why mutability is risky.
 *
 * After refactor:
 * - direct mutation should not compile (no setters)
 * - external modifications to tags should not affect the ticket
 * - service "updates" should return a NEW ticket instance
 */
public class TryIt {

    public static void main(String[] args) {
        TicketService service = new TicketService();

        IncidentTicket t = service.createTicket("TCK-1001", "reporter@example.com", "Payment failing on checkout");
        System.out.println("Created: " + t);

        System.out.println("Original priority: " + t.getPriority());

        IncidentTicket updated = service.escalateToCritical(t);

        System.out.println("After escalation:");
        System.out.println("Old ticket priority: " + t.getPriority());
        System.out.println("New ticket priority: " + updated.getPriority());

        // Checking if external mutation
        try {
            t.getTags().add("HACK");
        } catch (Exception e) {
            System.out.println("Tags cannot be modified externally!");
        }
    }
}
