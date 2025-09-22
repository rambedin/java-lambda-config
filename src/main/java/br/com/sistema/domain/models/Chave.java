package br.com.sistema.domain.models;

import br.com.sistema.domain.enums.TipoChave;
import lombok.*;

import java.io.Serializable;
import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper = false, onlyExplicitlyIncluded = true)
public class Chave implements Serializable {

    private static final long serialVersionUID = 1L;

    @EqualsAndHashCode.Include
    private String codigo;

    private Modelo modelo;

    private String nome;
    private String descricao;

    private TipoChave tipo;

    private String valorPadrao;

    private Integer ordemExibicao;

    private String valor;

    private List<Valor> valores;
}
