package com.projetosPessoais.toDoList.controller;

import com.projetosPessoais.toDoList.dto.TarefaRequestDTO;
import com.projetosPessoais.toDoList.dto.TarefaResponseDTO;
import com.projetosPessoais.toDoList.service.TarefasService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tarefas")
@CrossOrigin(origins = "*")
public class TarefaController {
    @Autowired
    private TarefasService service;

    @PostMapping()
    public ResponseEntity<TarefaResponseDTO> save(@RequestBody TarefaRequestDTO tarefa){
        TarefaResponseDTO tarefaCriada = service.save(tarefa);
        return ResponseEntity.status(HttpStatus.CREATED).body(tarefaCriada);
    }
    @PutMapping("/{id}")
    public ResponseEntity<TarefaResponseDTO> updateTarefa(@PathVariable  Long id, @RequestBody TarefaRequestDTO tarefa){
        TarefaResponseDTO tarefaAtualizada = service.update(id, tarefa);
        return ResponseEntity.ok(tarefaAtualizada);
    }
    @GetMapping("/{id}")
    public ResponseEntity<TarefaResponseDTO> getTarefa(@PathVariable Long id){
        TarefaResponseDTO tarefa = service.getById(id);
        return ResponseEntity.ok(tarefa);
    }
    @GetMapping()
    public ResponseEntity<List<TarefaResponseDTO>> getAllTarefas(){
        List<TarefaResponseDTO> tarefas = service.getAllById();
        return ResponseEntity.ok(tarefas);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTarefa(@PathVariable Long id){
        service.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
