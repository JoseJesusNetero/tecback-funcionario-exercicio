package br.uniesp.si.techback.dto;

import lombok.Data;

@Data
public class FuncionarioDTO {
    private Long id;
    private String nome;
    private String cargo;
    private Double salario;
}