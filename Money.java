
/**
 * Provides utility methods for monetary calculations.
 *
 * <p>All monetary values are represented in the smallest currency unit
 * to avoid floating-point rounding errors.
 */
public class Money {

    /** VAT rate expressed as a percentage. */
    public static final int VAT_RATE = 7;

    /**
     * Calculates the final price after discount and VAT.
     *
     * <p>The discount is applied before VAT.
     *
     * @param subtotal the subtotal in kobo; must not be negative
     * @param discountPercent discount percentage from 0 to 100
     * @return the final payable amount in kobo
     * @throws IllegalArgumentException if subtotal is negative or
     *         discountPercent is outside the range 0 to 100
     */
    public static long finalPrice(long subtotal, int discountPercent) {
        if (subtotal < 0 || discountPercent < 0 || discountPercent > 100) {
            throw new IllegalArgumentException("Invalid price or discount");
        }

        long discounted = subtotal - (subtotal * discountPercent / 100);
        return discounted + (discounted * VAT_RATE / 100);
    }
}

