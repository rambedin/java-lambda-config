package br.com.sistema.adapter.outbound.jpa.chave;

import br.com.sistema.application.port.outbound.ObterChavePort;
import br.com.sistema.application.port.outbound.PersistirChavePort;
import br.com.sistema.domain.models.Chave;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.Set;

@Component
public class ChaveRespositoryJpa implements ObterChavePort, PersistirChavePort {

    @Autowired
    private ChaveRepository repository;

    @Autowired
    private ChaveMapper mapper;

    @Override
    public Optional<Chave> obterPorCodigo(String codigo) {

        Optional<ChaveEntity> optionalChave = this.repository.findById(codigo);

        if(optionalChave.isPresent())
            return Optional.of(this.mapper.toModel(optionalChave.get()));
        else
            return Optional.empty();
    }

    @Override
    public List<Chave> obterPorCodigos(Set<String> codigos) {
        return List.of();
    }

    @Override
    public void salvar(Chave model) {
        this.repository.save(this.mapper.toEntity(model));
    }
}
