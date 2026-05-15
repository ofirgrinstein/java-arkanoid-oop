package biuoop;

/**
 * Helper for pausing the game loop.
 */
public class Sleeper {
    /**
     * Sleep for the given number of milliseconds.
     *
     * @param milliseconds milliseconds to sleep
     */
    public void sleepFor(long milliseconds) {
        try {
            Thread.sleep(milliseconds);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
