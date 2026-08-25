package vn.rikkei.cost;

import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.Map;

public record TraceMetadata(String department, String environment, String userId, String sessionId, String model, BigDecimal estimatedCost) {
  public Map<String, Object> toMap() { Map<String,Object> result = new LinkedHashMap<>(); result.put("department", department); result.put("environment", environment); result.put("userId", userId); result.put("sessionId", sessionId); result.put("model", model); result.put("estimatedCost", estimatedCost.toPlainString()); return result; }
}
