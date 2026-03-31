package br.com.fiap.cp02.api.cliente;

import jakarta.persistence.Column;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record DadosAtualizarCliente(
        @NotBlank //Não aceita nulos ou espaços em branco
        @Size(min = 3, max = 100) //define tamanho mínimo e/ou máximo
        String nome,

        @NotBlank
        @Email
        @Column(unique=true)
        String email,

        @Size(max = 20)
        String telefone,

        Long id){
}