// 322659285 Ofir Grinstein
package collision;

import geometry.Ball;
import geometry.Point;
import geometry.Rectangle;
import sprites.Velocity;

/**
 * The Collidable interface represents objects that can be collided with.
 * Objects implementing this interface are expected to define their collision shape,
 * and how they react to being hit by other objects.
 */
public interface Collidable {
    /**
     * Returns the collision rectangle of the object.
     *
     * @return the rectangle representing the collision area of the object
     */
    Rectangle getCollisionRectangle();

    /**
     * Called when a ball hits this object at a specific point.
     * Returns the new velocity the ball should have after the hit,
     * depending on how this object reacts to the collision.
     *
     * @param hitter          The ball that hit the collidable object.
     * @param collisionPoint  the point where the collision happened.
     * @param currentVelocity the ball's velocity before the hit.
     * @return the ball's new velocity after the collision.
     */
    Velocity hit(Ball hitter, Point collisionPoint, Velocity currentVelocity);
}