package pe.com.eshs.dev.stockapi.application.use_cases;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import pe.com.eshs.dev.stockapi.domain.model.Alert;
import pe.com.eshs.dev.stockapi.domain.port.in.FindAlertUseCase;
import pe.com.eshs.dev.stockapi.domain.port.out.AlertPersistancePort;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class FindAlertUseCaseImpl implements FindAlertUseCase {
  private final AlertPersistancePort alertPersistancePort;

  @Override
  public Mono<Alert> execute(Alert.AlertId id) {
    return alertPersistancePort.getById(id);
  }
}
