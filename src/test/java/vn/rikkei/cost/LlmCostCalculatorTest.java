package vn.rikkei.cost;

import static org.junit.jupiter.api.Assertions.assertEquals;
import java.math.BigDecimal;
import org.junit.jupiter.api.Test;

class LlmCostCalculatorTest {
  private final LlmCostCalculator calculator = new LlmCostCalculator();
  @Test void calculates15kInputAnd1200Output() { BigDecimal cost = calculator.calculateCost(15_000, 1_200, "gemini-2.5-flash"); assertEquals(new BigDecimal("0.001485000000"), cost); assertEquals("$0.00148500", calculator.formatCost(cost)); }
  @Test void calculates250kInputAnd45kOutput() { BigDecimal cost = calculator.calculateCost(250_000, 45_000, "gemini-2.5-flash"); assertEquals(new BigDecimal("0.032250000000"), cost); assertEquals("$0.03225000", calculator.formatCost(cost)); }
}
