/**
 * Checked exception: extends Exception (not RuntimeException), so the
 * compiler forces every caller to either catch it or declare it with
 * "throws". This is deliberate for a payment system — a caller must not
 * be able to silently ignore an insufficient-funds situation.
 */
public class InsufficientFundsException extends Exception {
    public InsufficientFundsException(String message) {
        super(message);
    }
}
