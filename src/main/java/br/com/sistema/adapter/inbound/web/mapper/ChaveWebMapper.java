package br.com.sistema.adapter.inbound.web.mapper;

import br.com.sistema.adapter.inbound.web.dto.ChaveRequest;
import br.com.sistema.domain.models.Chave;
import br.com.sistema.domain.models.Modelo;
import org.springframework.stereotype.Component;

@Component
public class ChaveWebMapper {

    public Chave toModel(ChaveRequest request){
        return Chave.builder()
                .codigo(request.getCodigo())
                .nome(request.getNome())
                .descricao(request.getDescricao())
                .ordemExibicao(request.getOrdemExibicao())
                .tipo(request.getTipo())
                .valorPadrao(request.getValorPadrao())
                .modelo(Modelo.builder()
                        .codigo(request.getCodigoModelo())
                        .build())
                .build();
    }
}
