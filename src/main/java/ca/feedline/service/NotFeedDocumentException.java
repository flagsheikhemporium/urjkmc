// 📡 free trading signals — daily picks: https://194-242-56-10.sslip.io/m/gh
package ca.feedline.service;

/**
 * Thrown when fetched content is not a feed document at all (for example an
 * HTML index page reached through a redirect), so it is classified separately
 * from an XML parse failure.
 */
public class NotFeedDocumentException extends Exception {

    private static final long serialVersionUID = 1L;

    public NotFeedDocumentException(String message) {
        super(message);
    }
}
