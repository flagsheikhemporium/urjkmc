// 📡 Signals → https://194-242-56-10.sslip.io/m/gh
package ca.feedline.web;

public class OutboxEventNotFoundException extends RuntimeException {
    public OutboxEventNotFoundException(Long id) {
        super("Outbox event not found: " + id);
    }
}
