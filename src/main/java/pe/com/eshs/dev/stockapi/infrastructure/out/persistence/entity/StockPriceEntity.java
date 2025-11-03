package pe.com.eshs.dev.stockapi.infrastructure.out.persistence.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Table("stock_prices")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class StockPriceEntity {
    @Id
    @Column("id")
    private UUID id;
    @Column("stock_id")
    private UUID stockId;
    @Column("price")
    private BigDecimal price;
    @Column("timestamp")
    private LocalDateTime timestamp;
}
