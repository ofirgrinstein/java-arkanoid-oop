package biuoop;

/**
 * Raised when a color with an alpha channel is not supported.
 */
public class AlphaChannelNotSupportedException extends IllegalArgumentException {
    /**
     * Creates a new exception.
     */
    public AlphaChannelNotSupportedException() {
        super();
    }

    /**
     * Creates a new exception.
     *
     * @param message the error message
     */
    public AlphaChannelNotSupportedException(String message) {
        super(message);
    }
}
