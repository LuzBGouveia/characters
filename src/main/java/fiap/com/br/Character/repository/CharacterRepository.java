package fiap.com.br.Character.repository;

import fiap.com.br.Character.entity.Character;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CharacterRepository extends JpaRepository<Character, Long> {
}
