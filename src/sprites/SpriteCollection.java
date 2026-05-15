// 322659285 Ofir Grinstein
package sprites;

import biuoop.DrawSurface;

import java.util.ArrayList;
import java.util.List;

/**
 * The SpriteCollection Class hold a collection of sprites and manage them.
 */
public class SpriteCollection {
    private final ArrayList<Sprite> sprites;

    /**
     * Construct SpriteCollection.
     */
    public SpriteCollection() {
        this.sprites = new ArrayList<>();
    }

    /**
     * Add Sprite object to the collection.
     *
     * @param s The Sprite object.
     */
    public void addSprite(Sprite s) {
        if (s != null) {
            sprites.add(s);
        }
    }

    /**
     * Call timePassed() on all sprites in the collection.
     */
    public void notifyAllTimePassed() {
        List<Sprite> tempList = new ArrayList<>(sprites);
        for (Sprite s : tempList) {
            s.timePassed();
        }
    }

    /**
     * Call drawOn(d) on all sprites in the collection.
     *
     * @param d The given surface to draw the Sprites.
     */
    public void drawAllOn(DrawSurface d) {
        for (Sprite s : sprites) {
            s.drawOn(d);
        }
    }

    /**
     * Removes a sprite from the collection.
     *
     * @param s The sprite to remove.
     */
    public void removeSprite(Sprite s) {
        if (s != null) {
            sprites.remove(s);
        }
    }
}
