package br.com.sistema.adapter.inbound.web.mapper;

import br.com.sistema.adapter.inbound.web.dto.ModeloPostRequest;
import br.com.sistema.adapter.inbound.web.dto.ModeloResponse;
import br.com.sistema.domain.models.Modelo;
import org.springframework.stereotype.Component;

@Component
public class ModeloWebMapper {

    public ModeloResponse toResponse(Modelo model){
        return ModeloResponse.builder()
                .codigo(model.getCodigo())
                .nome(model.getNome())
                .build();
    }

    public Modelo toModel(ModeloPostRequest request){
        return Modelo.builder()
                .nome(request.getNome())
                .descricao(request.getDescricao())
                .ordemExibicao(request.getOrdemExibicao())
                .build();
    }
}
