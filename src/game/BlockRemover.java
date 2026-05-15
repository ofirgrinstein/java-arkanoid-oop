// Ofir Grinstein 322659285
package game;

import geometry.Ball;
import sprites.Block;
import sprites.HitListener;

/**
 * BlockRemover is in charge of removing blocks from the game, as well as keeping count
 * of the number of blocks that remain.
 */
public class BlockRemover implements HitListener {
    private final Game game;
    private final Counter remainingBlocks;

    /**
     * Constructor for the BlockRemover.
     *
     * @param game            the game which contains the blocks.
     * @param remainingBlocks remaining blocks in the game
     */
    public BlockRemover(Game game, Counter remainingBlocks) {
        this.game = game;
        this.remainingBlocks = remainingBlocks;
    }

    /**
     * The method called when hit occurred, and it should remove the block from the game.
     * It also in charge to remove this listener from the block that is being removed from the game.
     *
     * @param beingHit the block that being hit.
     * @param hitter   the ball that hits the block.
     */
    public void hitEvent(Block beingHit, Ball hitter) {
        beingHit.removeFromGame(this.game);
        this.remainingBlocks.decrease(1);
    }
}
