package br.com.sistema.adapter.outbound.jpa.log;

import br.com.sistema.adapter.outbound.jpa.chave.ChaveEntity;
import br.com.sistema.adapter.outbound.jpa.valor.ValorEntity;
import lombok.*;

import javax.persistence.*;
import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper = false, onlyExplicitlyIncluded = true)
@Entity
@Table(name = "log")
public class LogEntity {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    @Column(name="codigo_log", nullable = false)
    private Long codigo;

    @Column(nullable = false, length = 9)
    private String funcional;

    @ManyToOne(fetch = FetchType.LAZY)
    private ValorEntity valor;

    @Column(nullable = false)
    private LocalDateTime dataHoraConfiguracao;

    @Lob
    @Column(nullable = false)
    private String descricaoJustificativaAlteracao;
}
