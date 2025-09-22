package br.com.sistema.application.service;

import br.com.sistema.application.port.inbound.PersistirChaveUseCase;
import br.com.sistema.application.port.outbound.*;
import br.com.sistema.domain.models.Chave;
import br.com.sistema.domain.models.Usuario;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Log4j2
@Service
public class ChaveService implements PersistirChaveUseCase {

    @Autowired
    private PersistirChavePort persistirChavePort;

    @Override
    public void salvar(Chave model, Usuario usuario) {

        String codigo = model.getCodigo();

        codigo = codigo.replaceAll("\\s+", "-").replace('.', '-');

        model.setCodigo(codigo);


        this.persistirChavePort.salvar(model);
    }
}
