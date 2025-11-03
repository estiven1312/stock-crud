package pe.com.eshs.dev.stockapi.application.use_cases;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestMapping;
import pe.com.eshs.dev.stockapi.domain.command.CreateAlertCommand;
import pe.com.eshs.dev.stockapi.domain.model.Alert;
import pe.com.eshs.dev.stockapi.domain.port.in.CreateAlertUseCase;
import pe.com.eshs.dev.stockapi.domain.port.out.AlertPersistancePort;
import pe.com.eshs.dev.stockapi.domain.port.out.StockPersistancePort;
import pe.com.eshs.dev.stockapi.shared.domain.Email;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class CreateAlertUseCaseImpl implements CreateAlertUseCase {

  private final AlertPersistancePort alertPersistancePort;
  private final StockPersistancePort stockPersistancePort;

  @Override
  public Mono<Void> execute(CreateAlertCommand command) {
    return stockPersistancePort
        .findById(command.stockId())
        .switchIfEmpty(
            Mono.error(new RuntimeException("Stock with id " + command.stockId() + " not found")))
        .flatMap(
            stock -> {
              Alert alert =
                  Alert.builder()
                      .stockId(command.stockId())
                      .condition(command.condition())
                      .action(command.action())
                      .targetPrice(command.targetPrice())
                      .email(command.email())
                      .createdAt(LocalDateTime.now())
                      .enabled(true)
                      .validUntil(command.validUntil())
                      .build();

              return alertPersistancePort.save(alert);
            })
        .then(Mono.empty());
  }
}
