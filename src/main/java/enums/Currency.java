package enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum Currency {
    US("USD"),
    EUR("EUR");

    private final String fullName;
}
