package fiap.com.br.Character.dto;


import fiap.com.br.Character.entity.Character;

import java.math.BigDecimal;
import java.time.LocalDate;

public record CharacterResponse(
        Long id,
        String name,
        String email,
        Integer age,
        String className,
        Integer level,
        BigDecimal hp,
        LocalDate createdAt
) {
    public static CharacterResponse fromEntity(Character character) {
        return new CharacterResponse(
                character.getId(),
                character.getName(),
                character.getEmail(),
                character.getAge(),
                character.getClassName(),
                character.getLevel(),
                character.getHp(),
                character.getCreatedAt()
        );
    }
}
