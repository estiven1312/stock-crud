package pe.com.eshs.dev.stockapi.infrastructure.out.persistence.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@AllArgsConstructor
@Data
@Table("stocks")
public class StockEntity {
  @Id
  @Column("id")
  private UUID id;

  @Column("symbol")
  private String symbol;

  @Column("name")
  private String name;

  @Column("exchange")
  private String exchange;

  @Column("last_price")
  private BigDecimal lastPrice;

  @Column("last_update")
  private LocalDateTime lastUpdate;
}
