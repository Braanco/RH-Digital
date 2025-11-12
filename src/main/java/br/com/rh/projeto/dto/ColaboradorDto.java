package br.com.rh.projeto.dto;

import org.springframework.validation.annotation.Validated;

import java.math.BigDecimal;
import java.time.LocalDate;

public record ColaboradorDto(
        @Validated String nome,
        @Validated Long cpf,
        @Validated String cargo,
        @Validated BigDecimal salario,
        @Validated LocalDate dataAdmissao,
        @Validated String email,
        @Validated Long telefone,
        @Validated String endereco
) {
}
