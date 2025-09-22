package br.com.sistema.adapter.outbound.jpa.valor;

import br.com.sistema.adapter.outbound.jpa.chave.ChaveEntity;
import br.com.sistema.adapter.outbound.jpa.log.LogEntity;
import br.com.sistema.adapter.outbound.jpa.modelo.ModeloEntity;
import br.com.sistema.domain.enums.TipoChave;
import br.com.sistema.domain.models.Valor;
import lombok.*;

import javax.persistence.*;
import java.util.List;
import java.util.Set;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper = false, onlyExplicitlyIncluded = true)
@Entity
@Table(name = "valor")
public class ValorEntity {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    @Column(name="codigo_valor", nullable = false)
    private Long codigo;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "codigo_chave")
    private ChaveEntity chave;

    @Lob
    @Column(nullable = true)
    private String valor;

    @OneToMany(fetch = FetchType.LAZY)
    @JoinColumn(name = "codigo_log")
    Set<LogEntity> logs;
}
