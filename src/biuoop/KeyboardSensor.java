package biuoop;

/**
 * Reports keyboard state.
 */
public interface KeyboardSensor {
    String LEFT_KEY = "left";
    String RIGHT_KEY = "right";
    String UP_KEY = "up";
    String DOWN_KEY = "down";
    String SPACE_KEY = "space";
    String ENTER_KEY = "enter";
    String RETURN_KEY = "return";

    /**
     * Check if a key is currently pressed.
     *
     * @param key the key name
     * @return true if the key is pressed
     */
    boolean isPressed(String key);
}
