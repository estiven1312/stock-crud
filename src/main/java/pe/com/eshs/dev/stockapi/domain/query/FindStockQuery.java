package pe.com.eshs.dev.stockapi.domain.query;

public record FindStockQuery(
    String symbol,
    String name
) {}
