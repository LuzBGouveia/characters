package fiap.com.br.Character.controller;

import fiap.com.br.Character.dto.CharacterRequest;
import fiap.com.br.Character.dto.CharacterResponse;
import fiap.com.br.Character.entity.Character;
import fiap.com.br.Character.service.CharacterService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/characters")
@RequiredArgsConstructor
public class CharacterController {

    private final CharacterService characterService;

    @GetMapping
    public List<CharacterResponse> findAll(){
        return characterService.findAll()
                .stream()
                .map(CharacterResponse::fromEntity) //method reference
                .toList();
    }

    @PostMapping
    public Character create(@RequestBody @Valid CharacterRequest characterRequest){
        return characterService.create(characterRequest.toEntity());
    }
}
