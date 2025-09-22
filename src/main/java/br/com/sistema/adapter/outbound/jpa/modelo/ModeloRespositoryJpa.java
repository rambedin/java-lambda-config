package br.com.sistema.adapter.outbound.jpa.modelo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ModeloRespositoryJpa {

    @Autowired
    private ModeloRepository repository;
}
