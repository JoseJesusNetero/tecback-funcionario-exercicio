package br.uniesp.si.techback.service;

import br.uniesp.si.techback.dto.FuncionarioDTO;
import br.uniesp.si.techback.mapper.FuncionarioMapper;
import br.uniesp.si.techback.model.Funcionario;
import br.uniesp.si.techback.repository.FuncionarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FuncionarioService {

    @Autowired
    private FuncionarioRepository repository;

    @Autowired
    private FuncionarioMapper mapper;

    public FuncionarioDTO salvar(FuncionarioDTO dto) {
        Funcionario funcionario = mapper.toEntity(dto);
        return mapper.toDTO(repository.save(funcionario));
    }

    public List<FuncionarioDTO> listarTodos() {
        return mapper.toDTOList(repository.findAll());
    }

    public FuncionarioDTO buscarPorId(Long id) {
        Funcionario funcionario = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Funcionário não encontrado"));
        return mapper.toDTO(funcionario);
    }

    public FuncionarioDTO atualizar(Long id, FuncionarioDTO dto) {
        if (!repository.existsById(id)) throw new RuntimeException("ID inexistente");
        Funcionario f = mapper.toEntity(dto);
        f.setId(id);
        return mapper.toDTO(repository.save(f));
    }

    public void excluir(Long id) {
        repository.deleteById(id);
    }
}
