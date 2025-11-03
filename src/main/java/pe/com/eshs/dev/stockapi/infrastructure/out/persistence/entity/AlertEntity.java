package pe.com.eshs.dev.stockapi.infrastructure.out.persistence.entity;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;
import pe.com.eshs.dev.stockapi.domain.model.Alert;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Table("alerts")
@Data
public class AlertEntity {
  @Id
  public UUID id;

  @Column("stock_id")
  public UUID stockId;

  @Column("target_price")
  public BigDecimal targetPrice;

  @Column("email")
  private String email; // User email to notify

  @Column("enabled")
  private Boolean enabled;

  private Alert.AlertCondition condition;

  @Column("created_at")
  private LocalDateTime createdAt;

  @Column("updated_at")
  private LocalDateTime updatedAt;

  @Column("valid_until")
  private LocalDateTime validUntil;

  private Alert.AlertAction action;
}
