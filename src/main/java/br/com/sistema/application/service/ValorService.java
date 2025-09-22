package br.com.sistema.application.service;

import br.com.sistema.application.exception.ObjetoNaoLocalizadoException;
import br.com.sistema.application.port.inbound.ObterValorUseCase;
import br.com.sistema.application.port.inbound.PersistirValorUseCase;
import br.com.sistema.application.port.outbound.ObterChavePort;
import br.com.sistema.application.port.outbound.ObterValorPort;
import br.com.sistema.application.port.outbound.PersistirLogPort;
import br.com.sistema.application.port.outbound.PersistirValorPort;
import br.com.sistema.domain.models.Chave;
import br.com.sistema.domain.models.Usuario;
import br.com.sistema.domain.models.Valor;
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
public class ValorService implements ObterValorUseCase, PersistirValorUseCase {

    @Autowired
    private ObterValorPort obterValorPort;

    @Autowired
    private ObterChavePort obterChavePort;

    @Autowired
    private PersistirValorPort persistirValorPort;

    @Autowired
    private PersistirLogPort persistirLogPort;

    @Override
    public Valor obterPorCodigo(String codigo) throws ObjetoNaoLocalizadoException {

        Optional<Valor> optValor = this.obterValorPort.obterPorCodigo(codigo);

        if(optValor.isPresent())
            return optValor.get();

        Optional<Chave> optChave = this.obterChavePort.obterPorCodigo(codigo);

        if(!optChave.isPresent())
            throw new ObjetoNaoLocalizadoException("Nenhuma configuração encontrada com a chave: [" + codigo + "]");

        Chave chave = optChave.get();

        if(chave.getValores() != null && chave.getValores().size() > 0){
            Optional<Valor> optionalValor = chave.getValores().stream().reduce((first, second) -> second);
            if(optionalValor.isPresent())
                return optionalValor.get();
        }

        return Valor.builder().chave(chave).valor(chave.getValorPadrao()).build();
    }

    @Override
    public Set<Valor> obterPorCodigos(Set<String> codigos) {

        /**
         * obtem as chaves existentes
         */
        List<Chave> chaves = this.obterChavePort.obterPorCodigos(codigos);

        /**
         * para cada chave. extrai o valor atualizado.
         */
        return chaves.stream().map(chave -> {

            /**
             * Verifica se a chave possui valores, se existir, assume o mais atualizado utilizando o reduce.
             */
            if(chave.getValores() != null && chave.getValores().size() > 0){
                Optional<Valor> optionalValor = chave.getValores().stream().reduce((first, second)-> second);
                if(optionalValor.isPresent())
                    return optionalValor.get();
            }

            /**
             * caso nao, possuir assume um valor padrão
             */
            return Valor.builder().chave(chave).valor(chave.getValorPadrao()).build();

        }).collect(Collectors.toSet());


    }

    @Override
    public Valor obterPorCodigoChave(String codigo) throws ObjetoNaoLocalizadoException {

        Optional<Valor> optionalValor = this.obterValorPort.obterPorCodigo(codigo);

       if(optionalValor.isPresent())
           return optionalValor.get();

       Optional<Chave> optionalChave = this.obterChavePort.obterPorCodigo(codigo);

       if(!optionalChave.isPresent())
           throw new ObjetoNaoLocalizadoException("Nenhuma configuração encontrada com a chave: '" + codigo + "'");

       Chave chave = optionalChave.get();

       if(chave.getValores() != null && chave.getValores().size() > 0){
           Optional<Valor> optionalValor1 = chave.getValores().stream().reduce((first, second) ->second);
           if(optionalValor1.isPresent())
               return optionalValor1.get();
       }

       return Valor.builder().chave(chave).valor(chave.getValorPadrao()).build();
    }

    @Override
    public void salvar(Valor model, Usuario usuario) throws ObjetoNaoLocalizadoException {

        String codigo = model.getChave().getCodigo();
        String valorStr = model.getValor();

        log.info("Persistindo valor: '{}' para a chave: '{}'", valorStr, codigo);

        Optional<Chave> optionalChave = this.obterChavePort.obterPorCodigo(codigo);

        if(optionalChave.isEmpty())
            throw new ObjetoNaoLocalizadoException("Chave '" + codigo + "' não encontrada.");

        Chave chave = optionalChave.get();

        Valor valor = this.persistirValorPort.salvar(Valor.builder().chave(chave).valor(valorStr).build());

        if(model.getLogs() != null && !model.getLogs().isEmpty()){

            model.getLogs().forEach(m -> {

                m.setDataHoraConfiguracao(LocalDateTime.now());
                m.setFuncional(usuario.getFuncional());
                m.setValor(valor);

                log.info(m);

                this.persistirLogPort.salvar(m);
            });

        }

    }
}
