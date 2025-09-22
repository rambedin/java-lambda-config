package br.com.sistema.adapter.inbound.web;

import br.com.sistema.adapter.inbound.web.mapper.ValorWebMapper;
import br.com.sistema.application.exception.ObjetoNaoLocalizadoException;
import br.com.sistema.application.port.inbound.ObterValorUseCase;
import br.com.sistema.domain.models.Valor;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Set;
import java.util.stream.Collectors;

@Log4j2
@CrossOrigin
@RestController
@RequestMapping("/valor")
public class ValorController {

    @Autowired
    private ObterValorUseCase obterValorUseCase;

    @Autowired
    private ValorWebMapper mapper;

    @GetMapping
    public ResponseEntity<?> obterPorChave(@RequestParam(name = "chave", required = true) Set<String> chaves){
        try{

            Set<Valor> response = this.obterValorUseCase.obterPorCodigos(chaves);

            return ResponseEntity.ok(response.stream().map(m -> this.mapper.toResponse(m)).collect(Collectors.toSet()));

        }
        catch (Exception e){
            log.error("Errro ao processar o endpoint: {}", e.getMessage());
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("{codigoChave}")
    public ResponseEntity<?> obterPorChave(@PathVariable(name = "codigoChave", required = true) String codigoChave){
        try{

            Valor response = this.obterValorUseCase.obterPorCodigoChave(codigoChave);
            return ResponseEntity.ok(this.mapper.toResponse(response));
        }
        catch (ObjetoNaoLocalizadoException onle){
            log.error(onle.getMessage());
            return ResponseEntity.notFound().build();
        }
        catch (Exception e){
            log.error("Errro ao processar o endpoint: {}", e.getMessage());
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

}
