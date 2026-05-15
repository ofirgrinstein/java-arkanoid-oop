// Ofir Grinstein 322659285
package game;

import geometry.Ball;
import sprites.Block;
import sprites.HitListener;

/**
 * ScoreTrackingListener implements HitListener in charge to update this counter when blocks are being hit and removed.
 */
public class ScoreTrackingListener implements HitListener {
    private final Counter currentScore;

    /**
     * Construct new ScoreTrackingListener.
     *
     * @param scoreCounter the counter that represent the user's score.
     */
    public ScoreTrackingListener(Counter scoreCounter) {
        this.currentScore = scoreCounter;
    }

    /**
     * The method called when the ball hit the block and score need to update.
     * Every time the ball hit the colorized block the score should increase by 5 points.
     *
     * @param beingHit the block that being hit.
     * @param hitter   the ball that hit the block.
     */
    public void hitEvent(Block beingHit, Ball hitter) {
        currentScore.increase(5);
    }
}
