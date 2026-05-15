// Ofir Grinstein 322659285
package game;

import geometry.Ball;
import sprites.Block;
import sprites.HitListener;

/**
 * BallRemover is a listener that will be in charge of removing balls, and updating an availabe-balls counter
 * when hit occurred with the death region.
 */
public class BallRemover implements HitListener {
    private final Game game;
    private final Counter ballCounter;

    /**
     * Constructor for the BallRemover.
     *
     * @param game the game which contains the ball.
     * @param ballCounter remaining balls in the game.
     */
    public BallRemover(Game game, Counter ballCounter) {
        this.game = game;
        this.ballCounter = ballCounter;
    }

    /**
     * The method called when hit occurred, and it should remove the ball from the game.
     * It also in charge to remove this listener from the block that is being removed from the game.
     *
     * @param beingHit the block that being hit.
     * @param hitter the ball that hits the block.
     */
    public void hitEvent(Block beingHit, Ball hitter) {
        hitter.removeFromGame(this.game);
        this.ballCounter.decrease(1);
    }
}
