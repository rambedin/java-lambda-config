package br.com.sistema.adapter.outbound.jpa.modelo;

import br.com.sistema.adapter.outbound.jpa.chave.ChaveEntity;
import lombok.*;

import javax.persistence.*;
import java.io.Serializable;
import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper = false, onlyExplicitlyIncluded = true)
@Entity
@Table(name = "modelo")
public class ModeloEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    @Column(name = "codigo_modelo", nullable = false)
    private Long codigo;

    @Column(length = 120, nullable = false)
    private String nome;

    @Lob
    @Column(nullable = false)
    private String descricao;

    @Builder.Default
    @Column(nullable = false)
    private Integer ordemExibicao = 0;

    @OneToMany(mappedBy = "modelo", fetch = FetchType.LAZY)
    private List<ChaveEntity> chaves;
}
