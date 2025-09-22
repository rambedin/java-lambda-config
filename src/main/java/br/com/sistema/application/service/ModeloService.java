package br.com.sistema.application.service;

import br.com.sistema.adapter.outbound.jpa.modelo.ModeloEntity;
import br.com.sistema.application.exception.ObjetoEmUsoException;
import br.com.sistema.application.exception.ObjetoNaoLocalizadoException;
import br.com.sistema.application.port.inbound.*;
import br.com.sistema.application.port.outbound.*;
import br.com.sistema.domain.models.Chave;
import br.com.sistema.domain.models.Modelo;
import br.com.sistema.domain.models.Usuario;
import br.com.sistema.domain.models.Valor;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Log4j2
@Service
public class ModeloService implements ObterModeloUseCase, PersistirModeloUseCase, ExcluirModeloUseCase {

    @Autowired
    private ObterModeloPort obterModeloPort;

    @Autowired
    private PersistirModeloPort persistirModeloPort;

    @Autowired
    private ExcluirModeloPort excluirModeloPort;

    @Override
    public void excluir(Long codigo) throws ObjetoNaoLocalizadoException, ObjetoEmUsoException {

        Optional<Modelo> optionalModelo = this.obterModeloPort.obterPorCodigo(codigo);

        if(optionalModelo.isPresent())
            this.excluirModeloPort.excluir(optionalModelo.get());
        else
            throw new ObjetoNaoLocalizadoException("Não foi encontrado nenhum registro de modelo com o código: '" + codigo + "'");
    }

    @Override
    public Set<Modelo> obterTodos() {
        return this.obterModeloPort.obterTodos();
    }

    @Override
    public void salvar(Modelo model, Usuario usuario) {
        this.persistirModeloPort.salvar(model);
    }
}

