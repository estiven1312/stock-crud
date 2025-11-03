package pe.com.eshs.dev.stockapi.domain.port.out;

import pe.com.eshs.dev.stockapi.domain.model.Alert;
import pe.com.eshs.dev.stockapi.domain.query.FindAlertQuery;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.UUID;

public interface AlertPersistancePort {

  Mono<Alert> save(Alert alert);

  Mono<Void> deleteById(Alert.AlertId id);

  Mono<Alert> getById(Alert.AlertId id);

  Flux<Alert> getActives();

  Flux<Alert> findByFilter(FindAlertQuery query);
}
