package br.uniesp.si.techback.mapper;

import br.uniesp.si.techback.dto.FuncionarioDTO;
import br.uniesp.si.techback.model.Funcionario;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class FuncionarioMapper {

    public Funcionario toEntity(FuncionarioDTO dto) {
        Funcionario funcionario = new Funcionario();
        funcionario.setId(dto.getId());
        funcionario.setNome(dto.getNome());
        funcionario.setCargo(dto.getCargo());
        funcionario.setSalario(dto.getSalario());
        return funcionario;
    }

    public FuncionarioDTO toDTO(Funcionario entity) {
        FuncionarioDTO dto = new FuncionarioDTO();
        dto.setId(entity.getId());
        dto.setNome(entity.getNome());
        dto.setCargo(entity.getCargo());
        dto.setSalario(entity.getSalario());
        return dto;
    }

    public List<FuncionarioDTO> toDTOList(List<Funcionario> list) {
        return list.stream().map(this::toDTO).collect(Collectors.toList());
    }
}