// IDOMA REINHARD
//CIS/SWE/24/008

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class LabUtilityCoverageTest {
    @Test
    void labOnePricingRegressionCasesPass() {
        PricingTest.main(new String[0]);
    }

    @Test
    void labTwoCaesarCipherRegressionCasesPass() {
        CaesarCipherTest.main(new String[0]);
    }

    @Test
    void labTwoIntegerDivisionRegressionCasesPass() {
        IntegerDivisionTest.main(new String[0]);
    }

    @Test
    void labTwoRegexRegressionCasesPass() {
        RegexWarmupTest.main(new String[0]);
    }

    @Test
    void labTwoStringProblemRegressionCasesPass() {
        StringProblemsTest.main(new String[0]);
    }

    @Test
    void labThreeEntryRuleRegressionCasesPass() {
        EntryRulesTest.main(new String[0]);
    }

    @Test
    void labFourLoanEligibilityRegressionCasesPass() {
        LoanEligibilityTest.main(new String[0]);
    }

    @Test
    void labFourStatisticsRegressionCasesPass() {
        StatsTest.main(new String[0]);
    }

    @Test
    void labFiveArrayAndMatrixRegressionCasesPass() throws Exception {
        ArrayMatrixTasksTest.main(new String[0]);
    }

    @Test
    void labFiveGradebookRegressionCasesPass() throws Exception {
        GradebookTest.main(new String[0]);
    }

    @Test
    void labFiveTableDrivenRegressionCasesPass() throws Exception {
        TableDrivenExamplesTest.main(new String[0]);
    }

    @Test
    void labFiveWordFrequencyRegressionCasesPass() throws Exception {
        WordFrequencyCounterTest.main(new String[0]);
    }

    @Test
    void labSixTemperatureReportRegressionCasesPass() {
        TemperatureReportTest.main(new String[0]);
    }

    @Test
    void labSevenAlgorithmRegressionCasesPass() {
        AlgorithmsToImplementTest.main(new String[0]);
    }

    @Test
    void labSevenBinarySearchRegressionCasesPass() {
        BinarySearchTraceTest.main(new String[0]);
    }

    @Test
    void labSevenFirstDuplicateRegressionCasesPass() {
        FirstDuplicateTest.main(new String[0]);
    }

    @Test
    void labSevenLoopRegressionCasesPass() {
        OffByOneHuntTest.main(new String[0]);
    }

    @Test
    void labEightCalculatorRegressionCasesPass() {
        CalculatorTest.main(new String[0]);
    }

    @Test
    void labEightOrderProcessorRegressionCasesPass() {
        OrderProcessorTest.main(new String[0]);
    }

    @Test
    void labEightShippingRegressionCasesPass() {
        EX8.ShippingCalculatorTest.main(new String[0]);
    }

    @Test
    void labEightShapeRegressionCasesPass() {
        EX8.ShapeTest.main(new String[0]);
    }

    @Test
    void labEightAgeParserRegressionCasesPass() {
        EX8.AgeParserTest.main(new String[0]);
    }

    @Test
    void subtotalMultipliesPriceByQuantity() {
        assertEquals(20.0, OrderDependencies.computeSubtotal(10.0, 2), 1.0e-9);
    }

    @Test
    void taxUsesDefaultOrSuppliedRate() {
        assertEquals(8.25, OrderDependencies.computeTax(100.0), 1.0e-9);
        assertEquals(5.0, OrderDependencies.computeTax(100.0, 0.05), 1.0e-9);
    }

    @Test
    void totalAddsTaxAndSubtractsDiscount() {
        assertEquals(95.0, OrderDependencies.computeTotal(100.0, 5.0, 10.0), 1.0e-9);
    }

    @Test
    void calculatedTotalIncludesSubtotalTaxAndDiscount() {
        assertEquals(38.3, OrderDependencies.calculateTotal(20.0, 2, 5.0), 1.0e-9);
    }

    @Test
    void moneyAddsCents() {
        assertEquals("3.75", new Money(125).add(new Money(250)).toString());
    }

    @Test
    void moneySubtractsCents() {
        assertEquals("1.25", new Money(250).subtract(new Money(125)).toString());
    }

    @Test
    void moneyMultipliesCents() {
        assertEquals("3.75", new Money(125).multiply(3).toString());
    }

    @Test
    void moneyFormatsZeroPaddedFractionsAndNegativeValues() {
        assertEquals("0.00", new Money(0).toString());
        assertEquals("1.05", new Money(105).toString());
        assertEquals("-1.05", new Money(-105).toString());
    }

    @Test
    void calculatorAdditionReturnsAValueWeakAssertion() {
        assertNotNull(Double.valueOf(Calculator.calculate(3.0, '+', 4.0)));
    }

    @Test
    void calculatorMainPrintsTheCalculationResult() throws Exception {
        InputStream originalInput = System.in;
        PrintStream originalOutput = System.out;
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        try {
            System.setIn(new ByteArrayInputStream(
                    "3 + 4".getBytes(StandardCharsets.UTF_8)));
            System.setOut(new PrintStream(output, true, StandardCharsets.UTF_8));
            Calculator.main(new String[0]);
        } finally {
            System.setIn(originalInput);
            System.setOut(originalOutput);
        }
        assertTrue(output.toString(StandardCharsets.UTF_8).contains("Result: 7.0"));
    }

    @Test
    void calculatorMainReportsAnInvalidOperator() throws Exception {
        InputStream originalInput = System.in;
        PrintStream originalOutput = System.out;
        PrintStream originalError = System.err;
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        ByteArrayOutputStream error = new ByteArrayOutputStream();
        try {
            System.setIn(new ByteArrayInputStream(
                    "3 ++ 4".getBytes(StandardCharsets.UTF_8)));
            System.setOut(new PrintStream(output, true, StandardCharsets.UTF_8));
            System.setErr(new PrintStream(error, true, StandardCharsets.UTF_8));
            Calculator.main(new String[0]);
        } finally {
            System.setIn(originalInput);
            System.setOut(originalOutput);
            System.setErr(originalError);
        }
        assertTrue(error.toString(StandardCharsets.UTF_8).contains("one operator character"));
    }

    @Test
    void temperatureReportMainPrintsConvertedValues() throws Exception {
        InputStream originalInput = System.in;
        PrintStream originalOutput = System.out;
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        try {
            System.setIn(new ByteArrayInputStream(
                    "0".getBytes(StandardCharsets.UTF_8)));
            System.setOut(new PrintStream(output, true, StandardCharsets.UTF_8));
            TemperatureReport.main(new String[0]);
        } finally {
            System.setIn(originalInput);
            System.setOut(originalOutput);
        }
        assertTrue(output.toString(StandardCharsets.UTF_8).contains("Kelvin: 273.15 K"));
    }

    @Test
    void orderDependenciesMainPrintsItsSummary() {
        PrintStream originalOutput = System.out;
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        try {
            System.setOut(new PrintStream(output, true, StandardCharsets.UTF_8));
            OrderDependencies.main(new String[0]);
        } finally {
            System.setOut(originalOutput);
        }
        assertTrue(output.toString(StandardCharsets.UTF_8).contains("Total:"));
    }
}
