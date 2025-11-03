package pe.com.eshs.dev.stockapi.infrastructure.out.persistence.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import pe.com.eshs.dev.stockapi.domain.model.Alert;
import pe.com.eshs.dev.stockapi.domain.model.Stock;
import pe.com.eshs.dev.stockapi.infrastructure.out.persistence.entity.AlertEntity;
import pe.com.eshs.dev.stockapi.infrastructure.out.persistence.entity.StockEntity;

@Mapper(componentModel = "spring")
public interface StockMapper {
  @Mapping(target = "id", source = "id.value")
  StockEntity toEntity(Stock stock);

  @Mapping(target = "id.value", source = "id")
  Stock toDomain(StockEntity stock);
}
