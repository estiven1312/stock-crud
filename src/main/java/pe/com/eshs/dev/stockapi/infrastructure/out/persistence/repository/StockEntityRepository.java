package pe.com.eshs.dev.stockapi.infrastructure.out.persistence.repository;

import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import pe.com.eshs.dev.stockapi.domain.model.Stock;
import pe.com.eshs.dev.stockapi.infrastructure.out.persistence.entity.StockEntity;
import reactor.core.publisher.Flux;

import java.util.UUID;

public interface StockEntityRepository extends ReactiveCrudRepository<StockEntity, UUID> {

  @Query(
      """
        SELECT * FROM stocks WHERE (:symbol IS NULL OR symbol = :symbol) AND (:name IS NULL OR name = :name)
      """)
  Flux<StockEntity> filterStocks(@Param("symbol") String symbol, @Param("name") String name);
}
