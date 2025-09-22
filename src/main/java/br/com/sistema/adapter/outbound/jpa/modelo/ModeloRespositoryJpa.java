package br.com.sistema.adapter.outbound.jpa.modelo;

import br.com.sistema.application.exception.ObjetoEmUsoException;
import br.com.sistema.application.exception.ObjetoNaoLocalizadoException;
import br.com.sistema.application.port.outbound.ExcluirModeloPort;
import br.com.sistema.application.port.outbound.ObterModeloPort;
import br.com.sistema.application.port.outbound.PersistirModeloPort;
import br.com.sistema.domain.models.Modelo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Component
public class ModeloRespositoryJpa implements ObterModeloPort, PersistirModeloPort, ExcluirModeloPort {

    @Autowired
    private ModeloRepository repository;

    @Autowired
    private ModeloMapper mapper;

    @Override
    public void excluir(Modelo model) throws ObjetoNaoLocalizadoException, ObjetoEmUsoException {
        this.repository.delete(this.mapper.toEntity(model));
    }

    @Override
    public Set<Modelo> obterTodos() {
        return this.repository.findAllByOrderByOrdemExibicaoAsc().stream().map(e -> this.mapper.toModel(e)).collect(Collectors.toSet());
    }

    @Override
    public Optional<Modelo> obterPorCodigo(Long codigo) throws ObjetoNaoLocalizadoException {
        Optional<ModeloEntity> optionalModeloEntity = this.repository.findById(codigo);
        if(optionalModeloEntity.isPresent())
            return Optional.of(this.mapper.toModel(optionalModeloEntity.get()));
        else
            return Optional.empty();
    }

    @Override
    public void salvar(Modelo model) {
        this.repository.save(this.mapper.toEntity(model));
    }
}
