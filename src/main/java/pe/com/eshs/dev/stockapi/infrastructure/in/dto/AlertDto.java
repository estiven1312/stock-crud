package pe.com.eshs.dev.stockapi.infrastructure.in.dto;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import pe.com.eshs.dev.stockapi.domain.command.CreateAlertCommand;
import pe.com.eshs.dev.stockapi.domain.command.UpdateAlertCommand;
import pe.com.eshs.dev.stockapi.domain.model.Alert;
import pe.com.eshs.dev.stockapi.domain.model.Stock;
import pe.com.eshs.dev.stockapi.shared.domain.Email;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class AlertDto {
  private static final Logger log = LoggerFactory.getLogger(AlertDto.class);

  public record CreateAlertRequest(
      String stockId,
      Alert.AlertCondition condition,
      Alert.AlertAction action,
      BigDecimal targetPrice,
      String email,
      LocalDateTime validUntil) {
    public CreateAlertCommand toCommand() {
      log.info(this.toString());
      return new CreateAlertCommand(
          Stock.StockId.fromString(this.stockId),
          this.condition,
          this.action,
          this.targetPrice,
          new Email(this.email),
          this.validUntil);
    }
  }

  public record UpdateAlertRequest(
      String stockId,
      Alert.AlertCondition condition,
      Alert.AlertAction action,
      BigDecimal targetPrice,
      String email,
      LocalDateTime validUntil) {
    public UpdateAlertCommand toCommand(String id) {
      return new UpdateAlertCommand(
          Alert.AlertId.fromString(id),
          Stock.StockId.fromString(stockId),
          condition,
          action,
          targetPrice,
          new Email(email),
          validUntil);
    }
  }
}
