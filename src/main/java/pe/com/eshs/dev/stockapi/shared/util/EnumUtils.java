package pe.com.eshs.dev.stockapi.shared.util;

import lombok.experimental.UtilityClass;

@UtilityClass
public class EnumUtils {
    public static String toStringOrNull(Enum<?> enumValue) {
        return enumValue != null ? enumValue.name() : null;
    }
}
