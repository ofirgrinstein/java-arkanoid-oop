// 322659285 Ofir Grinstein
package game;

import collision.Collidable;
import collision.CollisionInfo;
import geometry.Line;
import geometry.Point;

import java.util.ArrayList;
import java.util.List;

/**
 * The GameEnvironment class will be a collection of many objects a Ball can collide with.
 * The ball will know the game environment, and will use it to check for collisions and direct its movement.
 */
public class GameEnvironment {
    private final List<Collidable> collidables;

    /**
     * Construct game environment.
     */
    public GameEnvironment() {
        this.collidables = new ArrayList<>();
    }

    /**
     * Add collidable object to the environment.
     *
     * @param c The collidable object.
     */
    public void addCollidable(Collidable c) {
        if (c != null) {
            collidables.add(c);
        }
    }

    /**
     * Assume an object moving from line.start() to line.end().
     * If this object will not collide with any of the collidables
     * in this collection, return null. Else, return the information
     * about the closest collision that is going to occur.
     *
     * @param trajectory the trajectory of the moving object.
     * @return The CollisionInfo of the closest collision, otherwise return null if no collision occurs.
     */
    public CollisionInfo getClosestCollision(Line trajectory) {
        CollisionInfo closestInfo = null;
        double closestDistance = Double.MAX_VALUE;
        for (Collidable collidable : collidables) {
            Point intersection = trajectory.closestIntersectionToStartOfLine(collidable.getCollisionRectangle());
            if (intersection != null) {
                double currentDistance = trajectory.start().distance(intersection);
                // Update if it's the first found or the closest
                if (closestInfo == null || currentDistance < closestDistance) {
                    closestInfo = new CollisionInfo(intersection, collidable);
                    closestDistance = currentDistance;
                }
            }
        }
        return closestInfo;
    }

    /**
     * Checks if a point is located inside the collidable objects.
     *
     * @param point the point to check.
     * @return true if the point is inside the collidable object, false if it's outside.
     */
    public boolean isPointInsideCollidable(Point point) {
        for (Collidable element : collidables) {
            if (element.getCollisionRectangle().getUpperLeft().getX() < point.getX()
                    && element.getCollisionRectangle().getUpperLeft().getX()
                    + element.getCollisionRectangle().getWidth() > point.getX()) {
                if (element.getCollisionRectangle().getUpperLeft().getY() < point.getY()
                        && element.getCollisionRectangle().getUpperLeft().getY()
                        + element.getCollisionRectangle().getHeight() > point.getY()) {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Removes a collidable object from the environment.
     *
     * @param c The collidable object to remove.
     */
    public void removeCollidable(Collidable c) {
        if (c != null) {
            collidables.remove(c);
        }
    }
}