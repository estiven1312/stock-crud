package pe.com.eshs.dev.stockapi.infrastructure.out.persistence.repository;

import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import pe.com.eshs.dev.stockapi.infrastructure.out.persistence.entity.AlertEntity;
import reactor.core.publisher.Flux;

import java.time.LocalDateTime;
import java.util.UUID;

public interface AlertEntityRepository extends ReactiveCrudRepository<AlertEntity, UUID> {

  Flux<AlertEntity> findByEnabledTrue();

  /**
    * Dynamic filtering of alerts based on provided parameters.
    * If a parameter is null, it is ignored in the filtering criteria.
    * @param stockId Filter by stock ID
    * @param email Filter by email
    * @param condition Filter by condition
    * @param action Filter by action
    * @param createdAtBefore Filter alerts created before this date
    * @param createdAtAfter Filter alerts created after this date
   */
  @Query(
  """
    SELECT * FROM alerts
    WHERE (:stockId IS NULL OR stock_id = :stockId)
      AND (:email IS NULL OR email = :email)
      AND (:condition IS NULL OR condition::TEXT = :condition)
      AND (:action IS NULL OR action::TEXT = :action)
      AND (:createdAtBefore IS NULL OR created_at <= :createdAtBefore)
      AND (:createdAtAfter IS NULL OR created_at >= :createdAtAfter)
    """)
  Flux<AlertEntity> filterAlerts(
      UUID stockId,
      String email,
      String condition,
      String action,
      LocalDateTime createdAtBefore,
      LocalDateTime createdAtAfter);
}
