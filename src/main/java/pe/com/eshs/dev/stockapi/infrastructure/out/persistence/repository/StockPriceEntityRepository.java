package pe.com.eshs.dev.stockapi.infrastructure.out.persistence.repository;

import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import pe.com.eshs.dev.stockapi.infrastructure.out.persistence.entity.StockPriceEntity;

import java.util.UUID;

public interface StockPriceEntityRepository
    extends ReactiveCrudRepository<StockPriceEntity, UUID> {}
