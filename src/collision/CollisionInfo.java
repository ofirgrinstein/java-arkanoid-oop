// 322659285 Ofir Grinstein
package collision;

import geometry.Point;

/**
 * The class represent the information about collision between objects.
 */
public class CollisionInfo {
    private final Point collisionPoint;
    private final Collidable collisionObject;

    /**
     * Constructs CollisionInfo object with collision point and collidable object.
     *
     * @param collisionPoint  The collision point.
     * @param collisionObject The collidable object.
     */
    public CollisionInfo(Point collisionPoint, Collidable collisionObject) {
        this.collisionPoint = new Point(collisionPoint.getX(), collisionPoint.getY());
        this.collisionObject = collisionObject;
    }

    /**
     * @return the point at which the collision occurs.
     */
    public Point collisionPoint() {
        return new Point(this.collisionPoint.getX(), this.collisionPoint.getY());
    }

    /**
     * @return the collidable object.
     */
    public Collidable collisionObject() {
        return this.collisionObject;
    }
}