package br.com.sistema.adapter.outbound.jpa.modelo;

import br.com.sistema.domain.models.Chave;
import br.com.sistema.domain.models.Modelo;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class ModeloMapper {

    public ModeloEntity toEntity(Modelo model){
        return ModeloEntity.builder()
                .codigo(model.getCodigo())
                .descricao(model.getDescricao())
                .nome(model.getNome())
                .ordemExibicao(model.getOrdemExibicao())
                .build();
    }

    public Modelo toModel(ModeloEntity entity){

        List<Chave> chaves = new ArrayList<>();
        if(entity.getChaves() != null && entity.getChaves().size() > 0) {
            chaves = entity.getChaves().stream().map(e -> Chave.builder().codigo(e.getCodigo()).nome(e.getNome()).build()).collect(Collectors.toList());
        }

        return Modelo.builder()
                .codigo(entity.getCodigo())
                .codigo(entity.getCodigo())
                .descricao(entity.getDescricao())
                .nome(entity.getNome())
                .ordemExibicao(entity.getOrdemExibicao())
                .chaves(chaves)
                .build();
    }
}
