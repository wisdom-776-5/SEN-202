// IDOMA REINHARD
//CIS/SWE/24/008

public final class PricingTest {
    public static void main(String[] args) {
        check(Pricing.calculateTotal(1_999, 2, 825) == 4_328,
                "subtotal plus 8.25% tax should be 4,328 cents");
        check(Pricing.calculateTotal(1_000, 1, 1_250) == 1_125,
                "tax should be rounded to the nearest cent");
        check(Pricing.calculateTotal(1_000, 2, 1_000, 150) == 2_050,
                "discount should be subtracted from subtotal plus tax");
        check(Pricing.calculateTotal(500, 0, 825) == 0,
                "zero quantity should produce a zero total");

        expectIllegalArgument(() -> Pricing.calculateTotal(-1, 1, 0));
        expectIllegalArgument(() -> Pricing.calculateTotal(1, -1, 0));
        expectIllegalArgument(() -> Pricing.calculateTotal(1, 1, -1));
        expectIllegalArgument(() -> Pricing.calculateTotal(1, 1, 0, -1));
        expectArithmeticException(
                () -> Pricing.calculateTotal(Long.MAX_VALUE, 2, 0));

        System.out.println("All Pricing tests passed.");
    }

    private static void expectIllegalArgument(Runnable action) {
        try {
            action.run();
        } catch (IllegalArgumentException expected) {
            return;
        }
        throw new AssertionError("expected IllegalArgumentException");
    }

    private static void expectArithmeticException(Runnable action) {
        try {
            action.run();
        } catch (ArithmeticException expected) {
            return;
        }
        throw new AssertionError("expected ArithmeticException");
    }

    private static void check(boolean condition, String description) {
        if (!condition) {
            throw new AssertionError(description);
        }
    }
}
