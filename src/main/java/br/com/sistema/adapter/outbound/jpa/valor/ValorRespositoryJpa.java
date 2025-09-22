package br.com.sistema.adapter.outbound.jpa.valor;

import br.com.sistema.application.exception.ObjetoNaoLocalizadoException;
import br.com.sistema.application.port.outbound.ObterValorPort;
import br.com.sistema.application.port.outbound.PersistirValorPort;
import br.com.sistema.domain.models.Valor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class ValorRespositoryJpa implements ObterValorPort, PersistirValorPort {

    @Autowired
    private ValorRepository repository;

    @Autowired
    private ValorMapper mapper;

    @Override
    public Optional<Valor> obterPorCodigo(String codigo) {

        Optional<ValorEntity> optionalValor = this.repository.findFirstByChave_CodigoOrderByCodigoDesc(codigo);
        if(optionalValor.isPresent())
            return Optional.of(this.mapper.toModel(optionalValor.get()));

        return Optional.empty();
    }

    @Override
    public Valor salvar(Valor model) throws ObjetoNaoLocalizadoException {
        ValorEntity valorEntity = this.repository.save(this.mapper.toEntity(model));
        return this.mapper.toModel(valorEntity);
    }
}
