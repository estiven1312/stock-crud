package pe.com.eshs.dev.stockapi.domain.command;

import pe.com.eshs.dev.stockapi.domain.model.Alert;
import pe.com.eshs.dev.stockapi.domain.model.Stock;
import pe.com.eshs.dev.stockapi.shared.domain.Email;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record CreateAlertCommand(
    Stock.StockId stockId,
    Alert.AlertCondition condition,
    Alert.AlertAction action,
    BigDecimal targetPrice,
    Email email,
    LocalDateTime validUntil
    ) {}
