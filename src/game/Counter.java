// Ofir Grinstein 322659285
package game;

/**
 * Counter is a simple class that is used for counting things.
 * It keeps track of the number of remained blocks to the Game class.
 */
public class Counter {
    private int counter;

    /**
     * Constructor for the Counter with the value "0".
     */
    public Counter() {
        this.counter = 0;
    }

    /**
     * Increase the counter with given int.
     *
     * @param number the number to increase the counter.
     */
    void increase(int number) {
        counter = counter + number;
    }

    /**
     * Decrease the counter with given int.
     *
     * @param number the number to decrease the counter.
     */
    void decrease(int number) {
        counter = counter - number;
    }

    /**
     * Get the current value of the counter.
     *
     * @return the counter value.
     */
    public int getValue() {
        return counter;
    }

    /**
     * The method returns a string representation of the counter.
     *
     * @return a string representation of the counter's value.
     */
    @Override
    public String toString() {
        return "" + this.counter;
    }
}
