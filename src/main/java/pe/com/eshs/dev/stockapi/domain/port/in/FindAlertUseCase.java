package pe.com.eshs.dev.stockapi.domain.port.in;

import pe.com.eshs.dev.stockapi.domain.model.Alert;
import reactor.core.publisher.Mono;

public interface FindAlertUseCase {
  Mono<Alert> execute(Alert.AlertId id);
}
