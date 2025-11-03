package pe.com.eshs.dev.stockapi.infrastructure.out.persistence.adapter;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import pe.com.eshs.dev.stockapi.domain.model.Alert;
import pe.com.eshs.dev.stockapi.domain.port.out.AlertPersistancePort;
import pe.com.eshs.dev.stockapi.domain.port.out.StockPersistancePort;
import pe.com.eshs.dev.stockapi.domain.query.FindAlertQuery;
import pe.com.eshs.dev.stockapi.infrastructure.out.persistence.mapper.AlertMapper;
import pe.com.eshs.dev.stockapi.infrastructure.out.persistence.repository.AlertEntityRepository;
import pe.com.eshs.dev.stockapi.shared.util.EnumUtils;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Repository
@RequiredArgsConstructor
public class AlertPersistancePortImpl implements AlertPersistancePort {

  private final AlertEntityRepository alertEntityRepository;
  private final StockPersistancePort stockPersistancePort;
  private final AlertMapper alertMapper;

  @Override
  public Mono<Alert> save(Alert alert) {
    return alertEntityRepository.save(alertMapper.toEntity(alert)).map(alertMapper::toDomain);
  }

  @Override
  public Mono<Void> deleteById(Alert.AlertId id) {
    return alertEntityRepository
        .findById(id.value())
        .switchIfEmpty(Mono.error(new RuntimeException()))
        .flatMap(alertEntityRepository::delete);
  }

  @Override
  public Mono<Alert> getById(Alert.AlertId id) {
    return alertEntityRepository
        .findById(id.value())
        .map(alertMapper::toDomain)
        .switchIfEmpty(
            Mono.error(new RuntimeException("Alert with id " + id.value() + " not found")));
  }

  @Override
  public Flux<Alert> getActives() {
    return alertEntityRepository.findByEnabledTrue().map(alertMapper::toDomain);
  }

  @Override
  public Flux<Alert> findByFilter(FindAlertQuery query) {
    return alertEntityRepository
        .filterAlerts(
            query.stockId() != null ? query.stockId().value() : null,
            query.email() != null ? query.email().value() : null,
            EnumUtils.toStringOrNull(query.condition()),
            EnumUtils.toStringOrNull(query.action()),
            query.createdAtBefore(),
            query.createdAtAfter())
        .map(alertMapper::toDomain);
  }
}
