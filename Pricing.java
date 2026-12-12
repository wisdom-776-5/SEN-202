// IDOMA REINHARD
//CIS/SWE/24/008

import java.math.BigDecimal;
import java.math.RoundingMode;

public final class Pricing {
    private static final int BASIS_POINTS_PER_WHOLE = 10_000;

    private Pricing() {
    }

    public static long calculateTotal(
            long unitPriceInCents, int quantity, int taxRateBasisPoints) {
        return calculateTotal(unitPriceInCents, quantity, taxRateBasisPoints, 0);
    }

    public static long calculateTotal(
            long unitPriceInCents,
            int quantity,
            int taxRateBasisPoints,
            long discountInCents) {
        final long subtotalInCents = computeSubtotal(unitPriceInCents, quantity);
        final long taxInCents = computeTax(subtotalInCents, taxRateBasisPoints);
        final long totalInCents =
                computeTotal(subtotalInCents, taxInCents, discountInCents);
        return totalInCents;
    }

    private static long computeSubtotal(long unitPriceInCents, int quantity) {
        if (unitPriceInCents < 0 || quantity < 0) {
            throw new IllegalArgumentException("Price and quantity must not be negative");
        }
        return Math.multiplyExact(unitPriceInCents, quantity);
    }

    private static long computeTax(long subtotalInCents, int taxRateBasisPoints) {
        if (taxRateBasisPoints < 0) {
            throw new IllegalArgumentException("Tax rate must not be negative");
        }
        return BigDecimal.valueOf(subtotalInCents)
                .multiply(BigDecimal.valueOf(taxRateBasisPoints))
                .divide(
                        BigDecimal.valueOf(BASIS_POINTS_PER_WHOLE),
                        0,
                        RoundingMode.HALF_UP)
                .longValueExact();
    }

    private static long computeTotal(
            long subtotalInCents, long taxInCents, long discountInCents) {
        if (discountInCents < 0) {
            throw new IllegalArgumentException("Discount must not be negative");
        }
        return Math.subtractExact(
                Math.addExact(subtotalInCents, taxInCents), discountInCents);
    }
}
