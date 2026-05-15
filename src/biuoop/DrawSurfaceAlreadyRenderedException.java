package biuoop;

/**
 * Raised when a draw surface is used after it has already been shown.
 */
public class DrawSurfaceAlreadyRenderedException extends RuntimeException {
    /**
     * Creates a new exception.
     */
    public DrawSurfaceAlreadyRenderedException() {
        super();
    }

    /**
     * Creates a new exception.
     *
     * @param message the error message
     */
    public DrawSurfaceAlreadyRenderedException(String message) {
        super(message);
    }
}
