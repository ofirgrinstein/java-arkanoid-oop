// 322659285 Ofir Grinstein
package sprites;

import biuoop.DrawSurface;
import collision.Collidable;
import game.Game;
import geometry.Ball;
import geometry.Line;
import geometry.Point;
import geometry.Rectangle;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

/**
 * The blocks are obstacles that appear on the screen.
 */
public class Block implements Collidable, Sprite, HitNotifier {

    private final List<HitListener> hitListeners;
    private final Rectangle rect;
    private final Color color;
    private boolean isBlockBoundary;
    private boolean isBlockDeathRegion;

    /**
     * Construct new block with the given coordinates, width, height and color.
     *
     * @param upperLeft the upper left point of the block
     * @param width     the block width
     * @param height    the height of the block
     * @param color     the color of the block
     */
    public Block(Point upperLeft, double width, double height, Color color) {
        this.rect = new Rectangle(new Point(upperLeft.getX(), upperLeft.getY()), width, height);
        this.color = color;
        this.hitListeners = new ArrayList<>();

    }

    /**
     * Draw the block to the given screen.
     *
     * @param d the DrawSurface to draw on.
     */
    @Override
    public void drawOn(DrawSurface d) {
        if (isBlockDeathRegion) {
            return;
        }
        Point p = this.rect.getUpperLeft();
        int x = (int) p.getX();
        int y = (int) p.getY();
        int width = (int) rect.getWidth();
        int height = (int) rect.getHeight();
        d.setColor(color);
        d.fillRectangle(x, y, width, height);
        d.setColor(Color.black);
        d.drawRectangle(x, y, width, height);
    }

    /**
     * Notify that Time has passed.
     */
    @Override
    public void timePassed() {
    }

    /**
     * This method will be in charge of adding the block to the game, calling the appropriate game methods.
     *
     * @param g the game to add the block.
     */
    public void addToGame(Game g) {
        g.addSprite(this);
        g.addCollidable(this);
    }

    /**
     * Removes this block from the game by removing it from both
     * the sprite collection and the collidable environment.
     *
     * @param game the game from which this block should be removed.
     */
    public void removeFromGame(Game game) {
        game.removeSprite(this);
        game.removeCollidable(this);
    }

    /**
     * Add a HitListener to the notifier.
     *
     * @param hl The listener to add.
     */
    public void addHitListener(HitListener hl) {
        if (hl != null) {
            hitListeners.add(hl);
        }
    }

    /**
     * Remove a HitListener from the notifier.
     *
     * @param hl The listener to remove.
     */
    public void removeHitListener(HitListener hl) {
        if (hl != null) {
            hitListeners.remove(hl);
        }
    }

    /**
     * Returns the collision rectangle of the object.
     *
     * @return the rectangle representing the collision area of the object
     */
    @Override
    public Rectangle getCollisionRectangle() {
        return this.rect;
    }

    private void notifyHit(Ball hitter) {
        // Make a copy of the hitListeners before iterating over them.
        List<HitListener> listeners = new ArrayList<>(this.hitListeners);
        // Notify all listeners about a hit event:
        for (HitListener hl : listeners) {
            hl.hitEvent(this, hitter);
        }
    }

    /**
     * Called when a ball hits this object at a specific point.
     * Returns the new velocity the ball should have after the hit,
     * depending on how this object reacts to the collision.
     *
     * @param hitter          The hitting ball
     * @param collisionPoint  the point where the collision happened.
     * @param currentVelocity the ball's velocity before the hit.
     * @return the ball's new velocity after the collision.
     */
    public Velocity hit(Ball hitter, Point collisionPoint, Velocity currentVelocity) {
        if (!isBlockBoundary && !ballColorMatch(hitter) || this.isBlockDeathRegion) {
            hitter.setColor(this.color);
            this.notifyHit(hitter);
        }
        Line[] boundaries = this.rect.getLines(); // 0 = left, 1 = bottom, 2 = right, 3 = top
        // hit the left boundary.
        if (boundaries[0].isPointOnLine(collisionPoint)) {
            return new Velocity(-Math.abs(currentVelocity.getDx()), currentVelocity.getDy());
        }
        // hit the bottom boundary.
        if (boundaries[1].isPointOnLine(collisionPoint)) {
            return new Velocity(currentVelocity.getDx(), Math.abs(currentVelocity.getDy()));
        }
        // hit the right boundary.
        if (boundaries[2].isPointOnLine(collisionPoint)) {
            return new Velocity(Math.abs(currentVelocity.getDx()), currentVelocity.getDy());
        }
        // hit the top boundary.
        return new Velocity(currentVelocity.getDx(), Math.abs(currentVelocity.getDy()));
    }


    /**
     * Define the block as a boundary block.
     *
     * @param isBlockBoundary True if the block is a boundary block, false otherwise.
     */
    public void setBlockBoundary(boolean isBlockBoundary) {
        this.isBlockBoundary = isBlockBoundary;
    }

    /**
     * Define the block as a death region block.
     *
     * @param isBlockDeathRegion True if the block is a death region, false otherwise.
     */
    public void setBlockDeathRegion(boolean isBlockDeathRegion) {
        this.isBlockDeathRegion = isBlockDeathRegion;
    }

    /**
     * Checks whether the given ball has the same color as this block.
     *
     * @param ball the ball to compare with this block.
     * @return true if the ball's color matches this block's color, false otherwise.
     */
    public boolean ballColorMatch(Ball ball) {
        return this.color.equals(ball.getColor());
    }
}


