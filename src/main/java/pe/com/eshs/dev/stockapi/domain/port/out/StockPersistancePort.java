package pe.com.eshs.dev.stockapi.domain.port.out;

import pe.com.eshs.dev.stockapi.domain.model.Stock;
import pe.com.eshs.dev.stockapi.domain.query.FindStockQuery;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface StockPersistancePort {

    Flux<Stock> findAll();

    Mono<Stock> findById(Stock.StockId id);

    Flux<Stock> filter(FindStockQuery query);
}
