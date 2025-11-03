package pe.com.eshs.dev.stockapi.shared.domain;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public record Email(String value) {

  public static final String EMAIL_FORMAT_REGEX =
      "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$";
  private static final Logger log = LoggerFactory.getLogger(Email.class);

  public Email {
    if (!isValid(value)) {
      throw new IllegalArgumentException("Invalid email format : " + value );
    }
  }

  public boolean isValid(String value) {
    log.info("Validating email: {}", value);
    return value != null && value.matches(EMAIL_FORMAT_REGEX);
  }
}
