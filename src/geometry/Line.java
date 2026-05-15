// 322659285 Ofir Grinstein
package geometry;

import java.util.List;

/**
 * The Line class represents a line segment in a 2D space.
 */
public class Line {
    private static final double EPSILON = 1e-6;

    //Line in 2D represented by 2 Points
    private final Point start;
    private final Point end;

    /**
     * Constructs a new line with start and end points.
     *
     * @param start the start point
     * @param end   the end point
     */
    public Line(Point start, Point end) {
        this.start = start;
        this.end = end;
    }

    /**
     * Constructs a new Line with given coordinates.
     *
     * @param x1 the x-coordinate of the start point
     * @param y1 the y-coordinate of the start point
     * @param x2 the x-coordinate of the end point
     * @param y2 the y-coordinate of the end point
     */
    public Line(double x1, double y1, double x2, double y2) {
        this.start = new Point(x1, y1);
        this.end = new Point(x2, y2);
    }

    /**
     * Returns the start point of the line.
     *
     * @return the start point of the line
     */
    public Point start() {
        return new Point(start.getX(), start.getY());
    }

    /**
     * Calculates the incline of the line.
     *
     * @return the incline of the line.
     */
    public double incline() {
        return (Math.abs(this.start.getX() - this.end.getX()) < EPSILON)
                ? Double.POSITIVE_INFINITY
                : (this.start.getY() - this.end.getY()) / (this.start.getX() - this.end.getX());
    }

    /**
     * Returns the y-intercept of the line.
     *
     * @return the y-intercept of the line, if the line vertical return NaN.
     */
    public double yIntercept() {
        if (Double.isInfinite(this.incline())) {
            return Double.NaN;
        }
        // The incline is not vertical
        return this.start().getY() - this.incline() * this.start().getX();
    }

    /**
     * Checks if this line intersects another line.
     *
     * @param other the other line
     * @return true if they intersect, false otherwise
     */
    public boolean isIntersecting(Line other) {
        return this.intersectionWith(other) != null;
    }

    /**
     * Checks if a point is on the line.
     *
     * @param p the point to check
     * @return true if the point is on the line, false otherwise
     */
    public boolean isPointOnLine(Point p) {
        double collinear = (p.getY() - start.getY()) * (end.getX() - start.getX())
                - (p.getX() - start.getX()) * (end.getY() - start.getY());
        if (Math.abs(collinear) > EPSILON) {
            return false;
        }
        double skalar =
                (p.getX() - start.getX()) * (end.getX() - start.getX())
                        + (p.getY() - start.getY()) * (end.getY() - start.getY());
        if (skalar < -EPSILON) {
            return false;
        }
        double lenSq =
                Math.pow(end.getX() - start.getX(), 2)
                        + Math.pow(end.getY() - start.getY(), 2);
        return !(skalar - lenSq > EPSILON);
    }

    /**
     * Check if two lines intersect with both given lines.
     *
     * @param other1 first line
     * @param other2 second line
     * @return true if both lines intersect with this line, false otherwise
     */
    public boolean isIntersecting(Line other1, Line other2) {
        return this.isIntersecting(other1) && this.isIntersecting(other2);
    }

    /**
     * Checks whether two 1-D line segments overlap.
     *
     * @param a1 first endpoint of segment A
     * @param a2 second endpoint of segment A
     * @param b1 first endpoint of segment B
     * @param b2 second endpoint of segment B
     * @return true if the two segments share at least one common point, false otherwise
     */
    private static boolean segmentsOverlap(double a1, double a2, double b1, double b2) {
        double minA = Math.min(a1, a2), maxA = Math.max(a1, a2);
        double minB = Math.min(b1, b2), maxB = Math.max(b1, b2);
        return maxA >= minB && maxB >= minA;
    }

    /**
     * Finds the intersection point between two lines, if it exists, and null otherwise.
     *
     * @param other other line
     * @return the intersection point, or null if the lines do not intersect
     */
    public Point intersectionWith(Line other) {
        boolean thisVertical = Math.abs(start.getX() - end.getX()) < EPSILON;
        boolean otherVertical = Math.abs(other.start.getX() - other.end.getX()) < EPSILON;

        //both vertical
        if (thisVertical && otherVertical) {
            if (Math.abs(start.getX() - other.start.getX()) < EPSILON
                    && segmentsOverlap(start.getY(), end.getY(), other.start.getY(), other.end.getY())) {
                return null; // collinear overlap
            }
            return null; // parallel vertical without intersection
        }

        // one vertical
        if (thisVertical || otherVertical) {
            double x = thisVertical ? start.getX() : other.start.getX();
            double m = thisVertical ? other.incline() : this.incline();
            double b = thisVertical ? other.yIntercept() : this.yIntercept();
            double y = m * x + b;
            Point p = new Point(x, y);

            return (this.isPointOnLine(p) && other.isPointOnLine(p)) ? p : null;
        }

        // both non-vertical
        double m1 = this.incline();
        double m2 = other.incline();

        // parallel or almost parallel
        if (Math.abs(m1 - m2) < EPSILON) {
            if (Math.abs(this.yIntercept() - other.yIntercept()) < EPSILON
                    && segmentsOverlap(start.getX(), end.getX(), other.start.getX(), other.end.getX())) {
                return null;
            }
            return null; // no intersection
        }

        double x = (other.yIntercept() - this.yIntercept()) / (m1 - m2);
        double y = m1 * x + this.yIntercept();
        Point p = new Point(x, y);
        return (this.isPointOnLine(p) && other.isPointOnLine(p)) ? p : null;
    }

    /**
     * Compares two lines (this and other) for equality based on their coordinates.
     *
     * @param other the other line
     * @return true if the lines are equal, false otherwise
     */
    public boolean equals(Line other) {
        if (this == other) {
            return true;
        }
        // Check if both lines contain the same two points
        return (this.start.equals(other.start) && this.end.equals(other.end))
                || (this.start.equals(other.end) && this.end.equals(other.start));
    }


    /**
     * Check intersection between this line and given rectangle.
     *
     * @param rect the other Rectangle
     * @return null if no intersection occurred, otherwise closest intersection point to the start of the line.
     */
    public Point closestIntersectionToStartOfLine(Rectangle rect) {
        List<Point> intersectionPoints = rect.intersectionPoints(this);
        if (intersectionPoints == null || intersectionPoints.isEmpty()) {
            return null;
        }
        Point nearestPoint = intersectionPoints.get(0);
        double shortestDistance = this.start.distance(nearestPoint);

        for (Point p : intersectionPoints) {
            double currentDistance = this.start.distance(p);
            if (currentDistance < shortestDistance) {
                shortestDistance = currentDistance;
                nearestPoint = p;
            }
        }
        return nearestPoint;
    }
}