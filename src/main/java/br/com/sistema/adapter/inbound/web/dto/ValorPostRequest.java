package br.com.sistema.adapter.inbound.web.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

import javax.validation.constraints.NotBlank;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper = false, onlyExplicitlyIncluded = true)
public class ValorPostRequest {

    @EqualsAndHashCode.Include
    @NotBlank(message = "O campo 'chave' nao pode ser vazio.")
    @JsonProperty("chave")
    private String chave;

    @NotBlank(message = "O campo 'valor' nao pode ser vazio.")
    @JsonProperty("valor")
    private String valor;

    @JsonProperty("justificativa")
    private String justificativa;
}