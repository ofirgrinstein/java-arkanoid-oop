// 322659285 Ofir Grinstein
package game;

/**
 * The class used for running the game.
 * It initializes a new Game instance, sets up the game elements,
 * and starts the animation loop.
 */
public class Ass5Game {
    /**
     * The main method it creates a new Game object, initializes it, and runs the game loop.
     *
     * @param args command-line arguments
     */
    public static void main(String[] args) {
        Game game = new Game();
        game.initialize();
        game.run();
    }
}
