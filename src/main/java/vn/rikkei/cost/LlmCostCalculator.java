package vn.rikkei.cost;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Map;

public final class LlmCostCalculator {
  private static final BigDecimal MILLION = BigDecimal.valueOf(1_000_000L);
  private static final Map<String, Price> PRICES = Map.of("gemini-2.5-flash", new Price("0.075", "0.300"));
  public BigDecimal calculateCost(long inputTokens, long outputTokens, String model) {
    if (inputTokens < 0 || outputTokens < 0) throw new IllegalArgumentException("Token counts must be non-negative");
    Price price = PRICES.get(model);
    if (price == null) throw new IllegalArgumentException("Unsupported model: " + model);
    return BigDecimal.valueOf(inputTokens).multiply(price.input()).divide(MILLION, 12, RoundingMode.HALF_UP)
        .add(BigDecimal.valueOf(outputTokens).multiply(price.output()).divide(MILLION, 12, RoundingMode.HALF_UP));
  }
  public String formatCost(BigDecimal cost) { return "$" + cost.setScale(8, RoundingMode.HALF_UP).toPlainString(); }
  private record Price(BigDecimal input, BigDecimal output) { Price(String input, String output) { this(new BigDecimal(input), new BigDecimal(output)); } }
}
