package pe.com.eshs.dev.stockapi.infrastructure.out.persistence.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import pe.com.eshs.dev.stockapi.domain.model.Alert;
import pe.com.eshs.dev.stockapi.infrastructure.out.persistence.entity.AlertEntity;

@Mapper(componentModel = "spring")
public interface AlertMapper {
  @Mapping(target = "id", source = "id.value")
  @Mapping(target = "stockId", source = "stockId.value")
  @Mapping(target = "email", source = "email.value")
  AlertEntity toEntity(Alert alert);

  @Mapping(target = "stockId.value", source = "stockId")
  @Mapping(target = "email.value", source = "email")
  @Mapping(target = "id.value", source = "id")
  Alert toDomain(AlertEntity alert);
}
