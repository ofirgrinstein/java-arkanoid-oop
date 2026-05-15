// 322659285 Ofir Grinstein
package sprites;

import geometry.Point;

/**
 * Velocity specifies the change in position on the `x` and the `y` axes.
 */
public class Velocity {
    // Instance variables
    private double dx;
    private double dy;

    /**
     * Constructs a new Velocity with the specified changes in the x and y directions.
     *
     * @param dx the change in the x direction
     * @param dy the change in the y direction
     */
    public Velocity(double dx, double dy) {
        this.dx = dx;
        this.dy = dy;
    }

    /**
     * Returns the change in the x direction.
     *
     * @return the change in the x direction
     */
    public double getDx() {
        return this.dx;
    }

    /**
     * Returns the change in the y direction.
     *
     * @return the change in the y direction
     */
    public double getDy() {
        return this.dy;
    }

    /**
     * Sets a new value for the change in the x direction.
     *
     * @param newDx the new change in the x direction
     */
    public void setDx(double newDx) {
        this.dx = newDx;
    }

    /**
     * Sets a new value for the change in the y direction.
     *
     * @param newDy the new change in the y direction
     */
    public void setDy(double newDy) {
        this.dy = newDy;
    }

    /**
     * Take a point with position (x,y) and return a new point With position (x+dx, y+dy).
     *
     * @param p the point to apply the velocity to
     * @return a new point with the updated position
     */
    public Point applyToPoint(Point p) {
        return new Point(p.getX() + dx, p.getY() + dy);
    }

    /**
     * Create velocity object from an angle and speed.
     *
     * @param angle the angle of the velocity
     * @param speed the speed of the velocity
     * @return a new Velocity with the specified angle and speed
     */
    public static Velocity fromAngleAndSpeed(double angle, double speed) {
        double dx = speed * Math.sin(Math.toRadians(angle));
        double dy = -speed * Math.cos(Math.toRadians(angle));
        return new Velocity(dx, dy);
    }

    /**
     * Calculates and returns the speed of the velocity vector.
     *
     * @return the speed as a double.
     */
    public double getSpeed() {
        return Math.sqrt(dx * dx + dy * dy);
    }
}
