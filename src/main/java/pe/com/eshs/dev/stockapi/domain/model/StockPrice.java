package pe.com.eshs.dev.stockapi.domain.model;

import pe.com.eshs.dev.stockapi.shared.domain.UUIDGenerator;

import java.util.UUID;

public class StockPrice {

  public record StockPriceId(java.util.UUID value) {
    public static StockPriceId generate() {
      return new StockPriceId(UUIDGenerator.generate());
    }

    public static StockPriceId fromString(String uuid) {
      return new StockPriceId(
          UUIDGenerator.fromString(uuid));
    }
  }
}
