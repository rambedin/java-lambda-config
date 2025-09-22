package br.com.sistema.domain.models;

import lombok.*;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper = false, onlyExplicitlyIncluded = true)
public class Log implements Serializable {

    private static final long serialVersionUID = 1L;

    @EqualsAndHashCode.Include
    private Long codigo;

    private Valor valor;

    private String funcional;

    private LocalDateTime dataHoraConfiguracao;

    private String descricaoJustificativaAlteracao;

}
