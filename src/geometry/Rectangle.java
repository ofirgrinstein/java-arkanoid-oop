// 322659285 Ofir Grinstein
package geometry;

import java.util.ArrayList;
import java.util.List;

/**
 * This class represents a Rectangle with upper left point , width and height.
 */
public class Rectangle {
    private final Point upperLeft;
    private final double width;
    private final double height;
    static final int RECTANGLE_SIDE_NUM = 4;

    /**
     * Constructs a new Rectangle.
     *
     * @param upperLeft the upperLeft point of the rectangle.
     * @param width     the width of the Rectangle.
     * @param height    the height of the Rectangle.
     */
    public Rectangle(Point upperLeft, double width, double height) {
        this.upperLeft = upperLeft;
        this.width = width;
        this.height = height;
    }

    /**
     * @return the rectangle's width.
     */
    public double getWidth() {
        return width;
    }

    /**
     * @return the rectangle's height.
     */
    public double getHeight() {
        return height;
    }

    /**
     * @return The rectangle's upper-left point.
     */
    public Point getUpperLeft() {
        return upperLeft;
    }

    /**
     * The method organize the boundary of the rectangle in array of lines.
     * lines[0] = Left Boundary
     * lines[1] = Bottom Boundary
     * lines[2] = Right Boundary
     * lines[3] = Top Boundary
     *
     * @return the lines of the rectangle.
     */
    public Line[] getLines() {
        Line[] lines = new Line[RECTANGLE_SIDE_NUM];
        double upperLeftX = this.getUpperLeft().getX();
        double upperLeftY = this.getUpperLeft().getY();

        Point botLeft = new Point(upperLeftX, upperLeftY + getHeight());
        Point upperRight = new Point(upperLeftX + getWidth(), upperLeftY);
        Point botRight = new Point(upperLeftX + getWidth(), upperLeftY + getHeight());

        lines[0] = new Line(upperLeft, botLeft); // Left Boundary
        lines[1] = new Line(botLeft, botRight); // Bottom Boundary
        lines[2] = new Line(botRight, upperRight); // Right Boundary
        lines[3] = new Line(upperRight, upperLeft); // Top Boundary
        return lines;
    }

    /**
     * Return a List of intersection points with the specified line and this rectangle.
     *
     * @param line the line that possibly intersect with the rectangle.
     * @return a List of intersection points.
     */
    public java.util.List<Point> intersectionPoints(Line line) {
        Line[] lines = getLines();
        List<Point> intersectionPoints = new ArrayList<>();
        for (Line bound : lines) {
            if (line.isIntersecting(bound)) {
                Point boom = line.intersectionWith(bound);
                if (boom != null) {
                    intersectionPoints.add(boom);
                }
            }
        }
        return intersectionPoints;
    }
}


