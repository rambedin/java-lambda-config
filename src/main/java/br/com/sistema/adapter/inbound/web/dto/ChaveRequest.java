package br.com.sistema.adapter.inbound.web.dto;

import br.com.sistema.domain.enums.TipoChave;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper = false, onlyExplicitlyIncluded = true)
public class ChaveRequest {

    @JsonProperty("codigo")
    @NotBlank(message = "O campo 'código' nao pode ser vazio.")
    private String codigo;

    @NotNull(message = "O campo 'nome' nao pode ser nulo.")
    @JsonProperty("codigo_modelo")
    private Long codigoModelo;

    private String nome;

    private String descricao;

    @Builder.Default
    @JsonProperty("ordem_exibicao")
    private Integer ordemExibicao = 0;

    @Enumerated(EnumType.STRING)
    private TipoChave tipo;

    @JsonProperty("valor_padrao")
    private String valorPadrao;

}
