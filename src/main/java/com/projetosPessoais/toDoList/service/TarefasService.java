package com.projetosPessoais.toDoList.service;
import com.projetosPessoais.toDoList.dto.TarefaRequestDTO;
import com.projetosPessoais.toDoList.dto.TarefaResponseDTO;
import com.projetosPessoais.toDoList.entity.Tarefas;
import com.projetosPessoais.toDoList.exceptions.ResourceNotFoundException;
import com.projetosPessoais.toDoList.repository.TarefaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TarefasService {
    @Autowired
    private TarefaRepository repository;

    public TarefaResponseDTO save(TarefaRequestDTO tarefa){
        Tarefas novaTarefa = new Tarefas();
        novaTarefa.setNome(tarefa.nome());
        novaTarefa.setDescricao(tarefa.descricao());
        repository.save(novaTarefa);

        return new TarefaResponseDTO(novaTarefa.getId(), novaTarefa.getNome(), novaTarefa.getDescricao());
    }
    public TarefaResponseDTO update(Long id, TarefaRequestDTO tarefas){
        Tarefas tarefa = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Tarefa com ID " + id + " não encontrado."));
        tarefa.setNome(tarefas.nome());
        tarefa.setDescricao(tarefas.descricao());
        repository.save(tarefa);

        return new TarefaResponseDTO(tarefa.getId(), tarefa.getNome(), tarefa.getDescricao());
    }
    public TarefaResponseDTO getById(Long id){
        Tarefas tarefa = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Tarefa com ID " + id + " não encontrado."));
        return new TarefaResponseDTO(tarefa.getId(), tarefa.getNome(), tarefa.getDescricao());
    }
    public List<TarefaResponseDTO> getAllById(){
        return repository.findAll().stream()
                .map(t -> new TarefaResponseDTO(t.getId(), t.getNome(), t.getDescricao()))
                .toList();
    }
    public void deleteById(Long id){
        if (!(repository.existsById(id))){
            throw new ResourceNotFoundException("Tarefa com ID " + id + " não encontrado.");
        }
        repository.deleteById(id);
    }
}
