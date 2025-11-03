package pe.com.eshs.dev.stockapi.application.use_cases;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import pe.com.eshs.dev.stockapi.domain.command.CreateAlertCommand;
import pe.com.eshs.dev.stockapi.domain.command.UpdateAlertCommand;
import pe.com.eshs.dev.stockapi.domain.model.Alert;
import pe.com.eshs.dev.stockapi.domain.port.in.UpdateAlertUseCase;
import pe.com.eshs.dev.stockapi.domain.port.out.AlertPersistancePort;
import pe.com.eshs.dev.stockapi.domain.port.out.StockPersistancePort;
import pe.com.eshs.dev.stockapi.shared.domain.Email;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class UpdateAlertUseCaseImpl implements UpdateAlertUseCase {
  private final AlertPersistancePort alertPersistancePort;
  private final StockPersistancePort stockPersistancePort;

  @Override
  public Mono<Void> execute(UpdateAlertCommand command) {
    return stockPersistancePort
        .findById(command.stockId())
        .switchIfEmpty(
            Mono.error(new RuntimeException("Stock with id " + command.stockId() + " not found")))
        .flatMap(stock -> alertPersistancePort.getById(command.id()))
        .switchIfEmpty(
            Mono.error(new RuntimeException("Alert with id " + command.id() + " not found")))
        .map(
            existingAlert -> {
              existingAlert.setStockId(command.stockId());
              existingAlert.setCondition(command.condition());
              existingAlert.setAction(command.action());
              existingAlert.setTargetPrice(command.targetPrice());
              existingAlert.setEmail(command.email());
              existingAlert.setValidUntil(command.validUntil());
              existingAlert.setUpdatedAt(LocalDateTime.now());
              return existingAlert;
            })
        .flatMap(alertPersistancePort::save)
        .then(Mono.empty());
  }
}
