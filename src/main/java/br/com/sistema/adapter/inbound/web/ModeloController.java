package br.com.sistema.adapter.inbound.web;

import br.com.sistema.adapter.inbound.web.dto.ChaveRequest;
import br.com.sistema.adapter.inbound.web.dto.ModeloPostRequest;
import br.com.sistema.adapter.inbound.web.mapper.ModeloWebMapper;
import br.com.sistema.adapter.inbound.web.mapper.ValorWebMapper;
import br.com.sistema.application.exception.ObjetoNaoLocalizadoException;
import br.com.sistema.application.port.inbound.ExcluirModeloUseCase;
import br.com.sistema.application.port.inbound.ObterModeloUseCase;
import br.com.sistema.application.port.inbound.ObterValorUseCase;
import br.com.sistema.application.port.inbound.PersistirModeloUseCase;
import br.com.sistema.domain.models.Chave;
import br.com.sistema.domain.models.Modelo;
import br.com.sistema.domain.models.Usuario;
import br.com.sistema.domain.models.Valor;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.Set;
import java.util.stream.Collectors;

@Log4j2
@CrossOrigin
@RestController
@RequestMapping("/modelo")
public class ModeloController {

    @Autowired
    private ObterModeloUseCase obterModeloUseCase;

    @Autowired
    private PersistirModeloUseCase persistirModeloUseCase;

    @Autowired
    private ExcluirModeloUseCase excluirModeloUseCase;

    @Autowired
    private ModeloWebMapper mapper;

    @GetMapping
    public ResponseEntity<?> obterTodos(){
        try{
            Set<Modelo> response = this.obterModeloUseCase.obterTodos();
            return ResponseEntity.ok(response.stream().map(m -> this.mapper.toResponse(m)).collect(Collectors.toSet()));
        }
        catch (Exception e){
            log.error("Errro ao processar o endpoint: {}", e.getMessage());
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PostMapping
    @PreAuthorize("hasAnyAuthority('ROLE_ADMINISTRADOR')")
    public ResponseEntity<?> salvar(
            Authentication auth,
            @Valid @RequestBody ModeloPostRequest request){
        try{

            Usuario usuario = (Usuario) auth.getPrincipal();

            Modelo modelo = this.mapper.toModel(request);

            this.persistirModeloUseCase.salvar(modelo, usuario);
            return ResponseEntity.created(null).build();
        }
        catch (Exception e){
            log.error("Erro ao processar endpoint: {}", e.getMessage());
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @DeleteMapping("/{codigo}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMINISTRADOR')")
    public ResponseEntity<?> excluir(
            Authentication auth,
            @Valid @PathVariable(name = "codigo", required = true) Long codigo){
        try{

            Usuario usuario = (Usuario) auth.getPrincipal();

            this.excluirModeloUseCase.excluir(codigo);

            return ResponseEntity.ok().build();
        }
        catch (Exception e){
            log.error("Erro ao processar endpoint: {}", e.getMessage());
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
