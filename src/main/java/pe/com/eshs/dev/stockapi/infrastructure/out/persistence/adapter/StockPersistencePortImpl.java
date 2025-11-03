package pe.com.eshs.dev.stockapi.infrastructure.out.persistence.adapter;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import pe.com.eshs.dev.stockapi.domain.model.Stock;
import pe.com.eshs.dev.stockapi.domain.port.out.StockPersistancePort;
import pe.com.eshs.dev.stockapi.domain.query.FindStockQuery;
import pe.com.eshs.dev.stockapi.infrastructure.out.persistence.mapper.StockMapper;
import pe.com.eshs.dev.stockapi.infrastructure.out.persistence.repository.StockEntityRepository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class StockPersistencePortImpl implements StockPersistancePort {

  private final StockEntityRepository stockEntityRepository;
  private final StockMapper mapper;

  @Override
  public Flux<Stock> findAll() {
    return stockEntityRepository.findAll().map(mapper::toDomain);
  }

  @Override
  public Mono<Stock> findById(Stock.StockId id) {
    return stockEntityRepository.findById(id.value()).map(mapper::toDomain);
  }

  @Override
  public Flux<Stock> filter(FindStockQuery query) {
    return stockEntityRepository.filterStocks(query.symbol(), query.name()).map(mapper::toDomain);
  }
}
