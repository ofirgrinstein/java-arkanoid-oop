// Ofir Grinstein 322659285
package sprites;

/**
 * The HitNotifier interface indicate that objects that implement it send notifications when they are being hit.
 */
public interface HitNotifier {

    /**
     * Add a HitListener to the notifier.
     *
     * @param hl The listener to add.
     */
    void addHitListener(HitListener hl);

    /**
     * Remove a HitListener from the notifier.
     *
     * @param hl The listener to remove.
     */
    void removeHitListener(HitListener hl);
}
