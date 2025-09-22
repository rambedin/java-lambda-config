package br.com.sistema.adapter.inbound.web.mapper;

import br.com.sistema.adapter.inbound.web.dto.ValorPostRequest;
import br.com.sistema.adapter.inbound.web.dto.ValorResponse;
import br.com.sistema.domain.models.Chave;
import br.com.sistema.domain.models.Log;
import br.com.sistema.domain.models.Valor;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class ValorWebMapper {

    public ValorResponse toResponse(Valor model){
        return ValorResponse.builder()
                .chave(model.getChave().getCodigo())
                .tipo(model.getChave().getTipo().toString())
                .valor(model.getValor())
                .build();
    }

    public Valor toModel(ValorPostRequest request){

        List<Log> logs = new ArrayList<>();
        if(request.getJustificativa() != null)
            logs.add(Log.builder()
                            .descricaoJustificativaAlteracao(request.getJustificativa())
                    .build());

        return Valor.builder()
                .chave(Chave.builder()
                        .codigo(request.getChave())
                        .build())
                .valor(request.getValor())
                .logs(logs)
                .build();
    }
}
