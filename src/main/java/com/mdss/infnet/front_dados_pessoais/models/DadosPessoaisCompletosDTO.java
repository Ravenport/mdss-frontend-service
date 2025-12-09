package com.mdss.infnet.front_dados_pessoais.models;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class DadosPessoaisCompletosDTO {
    private String nome;
    private String cpf;
    private String email;
    private LocalDate dataNascimento;
}
