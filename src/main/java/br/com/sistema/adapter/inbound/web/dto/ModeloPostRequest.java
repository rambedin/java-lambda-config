package br.com.sistema.adapter.inbound.web.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

import javax.validation.constraints.NotBlank;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper = false, onlyExplicitlyIncluded = true)
public class ModeloPostRequest {

    @NotBlank(message = "O campo 'nome' nao pode ser vazio.")
    private String nome;

    @NotBlank(message = "O campo 'descricao' nao pode ser vazio.")
    private String descricao;

    @Builder.Default
    @JsonProperty("ordem")
    private Integer ordemExibicao = 0;
}