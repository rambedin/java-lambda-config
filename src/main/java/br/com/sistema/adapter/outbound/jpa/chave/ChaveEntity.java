package br.com.sistema.adapter.outbound.jpa.chave;

import br.com.sistema.adapter.outbound.jpa.modelo.ModeloEntity;
import br.com.sistema.adapter.outbound.jpa.valor.ValorEntity;
import br.com.sistema.domain.enums.TipoChave;
import br.com.sistema.domain.models.Valor;
import lombok.*;

import javax.persistence.*;
import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper = false, onlyExplicitlyIncluded = true)
@Entity
@Table(name = "chave")
public class ChaveEntity {

    private static final long serialVersionUID = 1L;

    @Id
    @EqualsAndHashCode.Include
    @Column(name="codigo_chave", length = 60, nullable = false)
    private String codigo;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "codigo_modelo")
    private ModeloEntity modelo;

    private String nome;

    private String descricao;

    @Enumerated(EnumType.STRING)
    @Column(length = 10, nullable = false)
    private TipoChave tipo;

    @Lob
    @Column(nullable = false)
    private String valorPadrao;

    @Builder.Default
    @Column(nullable = true)
    private Integer ordemExibicao = 0;

    @OneToMany(mappedBy = "chave", fetch = FetchType.LAZY)
    private List<ValorEntity> valores;
}
