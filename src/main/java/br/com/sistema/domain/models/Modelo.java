package br.com.sistema.domain.models;

import lombok.*;

import java.io.Serializable;
import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper = false, onlyExplicitlyIncluded = true)
public class Modelo implements Serializable {

    private static final long serialVersionUID = 1L;

    @EqualsAndHashCode.Include
    private Long codigo;

    private String nome;
    private String descricao;

    private Integer ordemExibicao;

    private List<Chave> chaves;

}
