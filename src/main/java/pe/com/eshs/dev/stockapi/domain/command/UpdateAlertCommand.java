package pe.com.eshs.dev.stockapi.domain.command;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import pe.com.eshs.dev.stockapi.domain.model.Alert;
import pe.com.eshs.dev.stockapi.domain.model.Stock;
import pe.com.eshs.dev.stockapi.shared.domain.Email;

public record UpdateAlertCommand(
    Alert.AlertId id,
    Stock.StockId stockId,
    Alert.AlertCondition condition,
    Alert.AlertAction action,
    BigDecimal targetPrice,
    Email email,
    LocalDateTime validUntil) {}
