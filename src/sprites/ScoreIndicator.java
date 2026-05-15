// Ofir Grinstein 322659285
package sprites;

import biuoop.DrawSurface;
import game.Counter;
import game.Game;

/**
 * ScoreIndicator which will be in charge of displaying the current score.
 * The ScoreIndicator will hold a reference to the scores counter,
 * and will be added to the game as a sprite positioned at the top of the screen.
 */
public class ScoreIndicator implements Sprite {
    private final Counter score;

    /**
     * Construct new ScoreIndicator.
     *
     * @param score the counter that represent the user's score.
     */
    public ScoreIndicator(Counter score) {
        this.score = score;
    }

    /**
     * Notify that Time has passed.
     */
    public void timePassed() {
    }

    /**
     * This method will be in charge of adding the score to the sprites collection in the game.
     *
     * @param g the game to add the block.
     */

    public void addToGame(Game g) {
        g.addSprite(this);
    }

    /**
     * The method draw the user's score on given surface.
     *
     * @param s The DrawSurface to display the score.
     */
    public void drawOn(DrawSurface s) {
        s.drawText(350, 14, "Score: " + score.getValue(), 16);
    }
}
