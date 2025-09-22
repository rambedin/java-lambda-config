package br.com.sistema.adapter.outbound.jpa.chave;

import br.com.sistema.domain.models.Chave;
import br.com.sistema.domain.models.Log;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class ChaveMapper {


    public ChaveEntity toEntity(Chave model){
        return ChaveEntity.builder()
                .codigo(model.getCodigo())
                .descricao(model.getDescricao())
                .nome(model.getNome())
                .ordemExibicao(model.getOrdemExibicao())
                .tipo(model.getTipo())
                .valorPadrao(model.getValorPadrao())
                .build();
    }

    public Chave toModel(ChaveEntity entity){

        List<Log> logs = new ArrayList<>();

        return Chave.builder()
                .codigo(entity.getCodigo())
                .descricao(entity.getDescricao())
                .nome(entity.getNome())
                .ordemExibicao(entity.getOrdemExibicao())
                .tipo(entity.getTipo())
                .valorPadrao(entity.getValorPadrao())
                .build();
    }
}
