package br.com.sistema.adapter.inbound.web.mapper;

import br.com.sistema.adapter.inbound.web.dto.ValorResponse;
import br.com.sistema.domain.models.Valor;
import org.springframework.stereotype.Component;

@Component
public class ValorWebMapper {

    public ValorResponse toResponse(Valor model){
        return ValorResponse.builder()
                .chave(model.getChave().getCodigo())
                .tipo(model.getChave().getTipo().toString())
                .valor(model.getValor())
                .build();
    }
}
