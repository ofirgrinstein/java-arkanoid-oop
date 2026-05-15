// 322659285 Ofir Grinstein
package sprites;

import biuoop.DrawSurface;

/**
 * The Sprite is a game object that can be drawn to the screen , and can be notified that
 * Time has passed (so that they know to change their position / shape / appearance / etc).
 */
public interface Sprite {
    /**
     * Draw the sprite to the given surface.
     *
     * @param d the DrawSurface to draw on.
     */
    void drawOn(DrawSurface d);

    /**
     * Notify that Time has passed (so that they know to change their position / shape / appearance / etc).
     */
    void timePassed();
}
