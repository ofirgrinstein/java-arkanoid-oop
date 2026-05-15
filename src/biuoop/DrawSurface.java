package biuoop;

import java.awt.Color;
import java.awt.Image;
import java.awt.Polygon;

/**
 * A drawing surface for the game window.
 */
public interface DrawSurface {
    /**
     * Return the surface width.
     *
     * @return width in pixels
     */
    int getWidth();

    /**
     * Return the surface height.
     *
     * @return height in pixels
     */
    int getHeight();

    /**
     * Set the active drawing color.
     *
     * @param color the drawing color
     */
    void setColor(Color color);

    /**
     * Draw a line.
     *
     * @param x1 start x
     * @param y1 start y
     * @param x2 end x
     * @param y2 end y
     */
    void drawLine(int x1, int y1, int x2, int y2);

    /**
     * Draw an oval.
     *
     * @param x upper-left x
     * @param y upper-left y
     * @param width width
     * @param height height
     */
    void drawOval(int x, int y, int width, int height);

    /**
     * Fill an oval.
     *
     * @param x upper-left x
     * @param y upper-left y
     * @param width width
     * @param height height
     */
    void fillOval(int x, int y, int width, int height);

    /**
     * Draw a rectangle.
     *
     * @param x upper-left x
     * @param y upper-left y
     * @param width width
     * @param height height
     */
    void drawRectangle(int x, int y, int width, int height);

    /**
     * Fill a rectangle.
     *
     * @param x upper-left x
     * @param y upper-left y
     * @param width width
     * @param height height
     */
    void fillRectangle(int x, int y, int width, int height);

    /**
     * Draw an image.
     *
     * @param x upper-left x
     * @param y upper-left y
     * @param image the image to draw
     */
    void drawImage(int x, int y, Image image);

    /**
     * Draw a circle.
     *
     * @param x center x
     * @param y center y
     * @param radius radius
     */
    void drawCircle(int x, int y, int radius);

    /**
     * Fill a circle.
     *
     * @param x center x
     * @param y center y
     * @param radius radius
     */
    void fillCircle(int x, int y, int radius);

    /**
     * Draw text.
     *
     * @param x text x
     * @param y text y
     * @param text text to draw
     * @param fontSize font size
     */
    void drawText(int x, int y, String text, int fontSize);

    /**
     * Draw a polygon.
     *
     * @param polygon the polygon
     */
    void drawPolygon(Polygon polygon);

    /**
     * Fill a polygon.
     *
     * @param polygon the polygon
     */
    void fillPolygon(Polygon polygon);
}
