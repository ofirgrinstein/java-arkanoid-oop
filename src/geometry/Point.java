// 322659285 Ofir Grinstein
package geometry;

/**
 * This class represents a point in 2D space.
 */
public class Point {
    private static final double EPSILON = 1e-6;

    //Point in 2D represented by X and Y
    private final double x;
    private final double y;

    /**
     * Constructs a new point.
     *
     * @param x the x-coordinate of the point
     * @param y the y-coordinate of the point
     */
    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Calculate the distance between two points.
     *
     * @param other the other point to compare.
     * @return the distance between two points
     */
    public double distance(Point other) {
        double dx = this.x - other.getX();
        double dy = this.y - other.getY();
        return Math.sqrt((dx * dx) + (dy * dy));
    }

    /**
     * Checks if this point is equal to another point.
     * by calculate the distance between their coordinates with threshold.
     *
     * @param other the other point
     * @return true if the points are equal, false otherwise
     */
    public boolean equals(Point other) {
        if (other == null) {
            return false;
        }
        return Math.abs(this.x - other.getX()) < EPSILON && Math.abs(this.y - other.getY()) < EPSILON;
    }

    /**
     * Returns the x-coordinate of this point.
     *
     * @return the x-coordinate of this point.
     */
    public double getX() {
        return this.x;
    }

    /**
     * Returns the Y-coordinate of this point.
     *
     * @return the Y-coordinate of this point.
     */
    public double getY() {
        return this.y;
    }
}