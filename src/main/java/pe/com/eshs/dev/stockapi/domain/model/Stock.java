package pe.com.eshs.dev.stockapi.domain.model;

import lombok.Data;
import pe.com.eshs.dev.stockapi.shared.domain.UUIDGenerator;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
public class Stock {
  private StockId id;
  private String symbol;
  private String name;
  private String exchange;
  private BigDecimal lastPrice;
  private LocalDateTime lastUpdate;

  public record StockId(UUID value) {

    public static StockId generate() {
      return new StockId(UUIDGenerator.generate());
    }

    public static StockId fromString(String uuid) {
      return new StockId(UUIDGenerator.fromString(uuid));
    }
  }
}
