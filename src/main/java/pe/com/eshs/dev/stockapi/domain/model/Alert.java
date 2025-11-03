package pe.com.eshs.dev.stockapi.domain.model;

import lombok.Builder;
import lombok.Data;
import pe.com.eshs.dev.stockapi.shared.domain.Email;
import pe.com.eshs.dev.stockapi.shared.domain.UUIDGenerator;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

@Data
public class Alert {
  public AlertId id;

  public Stock.StockId stockId;

  public BigDecimal targetPrice;

  private Email email;

  private Boolean enabled;

  private AlertCondition condition;

  private LocalDateTime createdAt;

  private LocalDateTime updatedAt;

  private LocalDateTime validUntil;

  private AlertAction action;

  @Builder
  private Alert(
      AlertId id,
      Stock.StockId stockId,
      BigDecimal targetPrice,
      Email email,
      Boolean enabled,
      AlertCondition condition,
      LocalDateTime createdAt,
      LocalDateTime updatedAt,
      LocalDateTime validUntil,
      AlertAction action) {
    this.id = id;
    this.stockId = Objects.requireNonNull(stockId);
    setTargetPrice(targetPrice);
    this.email = email;
    this.enabled = enabled;
    this.condition = Objects.requireNonNull(condition);
    this.createdAt = createdAt;
    this.updatedAt = updatedAt;
    this.validUntil = validUntil;
    this.action = Objects.requireNonNull(action);
  }

  public void setTargetPrice(BigDecimal targetPrice) {
    Objects.requireNonNull(targetPrice);
    if (targetPrice.compareTo(BigDecimal.ZERO) <= 0) {
      throw new IllegalArgumentException("Target price must be greater than zero");
    }
    this.targetPrice = targetPrice;
  }

  public record AlertId(UUID value) {
    public static AlertId generate() {
      return new AlertId(UUIDGenerator.generate());
    }

    public static AlertId fromString(String uuid) {
      return new AlertId(UUIDGenerator.fromString(uuid));
    }
  }

  public enum AlertCondition {
    ABOVE,
    BELOW;
  }

  public enum AlertAction {
    BUY,
    SELL;
  }
}
