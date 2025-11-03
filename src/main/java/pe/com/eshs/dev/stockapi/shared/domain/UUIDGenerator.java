package pe.com.eshs.dev.stockapi.shared.domain;

import lombok.experimental.UtilityClass;

import java.util.UUID;

@UtilityClass
public class UUIDGenerator {

  public UUID generate() {
    return UUID.randomUUID();
  }

  public UUID fromString(String uuid) {
    return UUID.fromString(uuid);
  }
}
