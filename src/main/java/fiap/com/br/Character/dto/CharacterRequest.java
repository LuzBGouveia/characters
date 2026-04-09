package fiap.com.br.Character.dto;

import fiap.com.br.Character.entity.Character;
import java.math.BigDecimal;
import java.time.LocalDate;
import jakarta.validation.constraints.*;

public record CharacterRequest(
        @NotBlank
        @Size(min = 3, max = 50, message = "O nome deve conter de 3 a 50 caracteres.")
        String name,
        @Email
        String email,
        @Min(12) @Max(120)
        Integer age,
        @NotBlank
        String className,
        @Min(1) @Max(100)
        Integer level,
        @Min(0)
        BigDecimal hp,
        @Past
        LocalDate createdAt
) {
    public Character toEntity() {
        return Character.builder()
                .name(name)
                .email(email)
                .age(age)
                .className(className)
                .level(level)
                .hp(hp)
                .createdAt(createdAt)
                .build();
    }
}
