// Ofir Grinstein 322659285
package sprites;

import geometry.Ball;

/**
 * The HitListener interface implemented by objects that want to be notified of hit events.
 */
public interface HitListener {

    /**
     * This method is called whenever the beingHit object is hit.
     * The hitter parameter is the Ball that's doing the hitting.
     *
     * @param beingHit The block that is being hit.
     * @param hitter   The ball that is hitting the block.
     */
    void hitEvent(Block beingHit, Ball hitter);
}
