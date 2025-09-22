package br.com.sistema.adapter.inbound.web;

import br.com.sistema.adapter.inbound.web.dto.ChaveRequest;
import br.com.sistema.adapter.inbound.web.mapper.ChaveWebMapper;
import br.com.sistema.application.port.inbound.ObterValorUseCase;
import br.com.sistema.application.port.inbound.PersistirChaveUseCase;
import br.com.sistema.domain.models.Chave;
import br.com.sistema.domain.models.Usuario;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@Log4j2
@CrossOrigin
@RestController
@RequestMapping("/chave")
@RequiredArgsConstructor
public class ChaveController {

    private final ObterValorUseCase obterValorUseCase;

    private final PersistirChaveUseCase persistirChaveUseCase;

    private final ChaveWebMapper mapper;

    @PostMapping
    @PreAuthorize("hasAnyAuthority('ROLE_ADMINISTRADOR')")
    public ResponseEntity<?> salvar(
            Authentication auth,
            @Valid @RequestBody ChaveRequest request){
        try{

            Usuario usuario = (Usuario) auth.getPrincipal();

            Chave chave = this.mapper.toModel(request);

            this.persistirChaveUseCase.salvar(chave, usuario);
            return ResponseEntity.created(null).build();
        }
        catch (Exception e){
            log.error("Erro ao processar endpoint: {}", e.getMessage());
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

}
