package pe.com.eshs.dev.stockapi.domain.query;

import pe.com.eshs.dev.stockapi.domain.model.Alert;
import pe.com.eshs.dev.stockapi.domain.model.Stock;
import pe.com.eshs.dev.stockapi.shared.domain.Email;

import java.time.LocalDateTime;

public record FindAlertQuery(
    Stock.StockId stockId,
    Email email,
    Boolean enabled,
    Alert.AlertCondition condition,
    Alert.AlertAction action,
    LocalDateTime createdAtBefore,
    LocalDateTime createdAtAfter) {}
