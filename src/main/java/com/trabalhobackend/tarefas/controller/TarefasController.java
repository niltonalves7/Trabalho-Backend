package com.trabalhobackend.tarefas.controller;
import com.trabalhobackend.tarefas.model.Tarefa;
import com.trabalhobackend.tarefas.repository.tarefasRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/tarefas")
public class TarefasController {

    private final tarefasRepository tarefasRepository;

    public TarefasController(tarefasRepository tarefasRepository) {
        this.tarefasRepository = tarefasRepository;
    }

    @GetMapping
    public List<Tarefa> getTodasTarefas() {
        return tarefasRepository.findAll();
    }

    @GetMapping("/{id}")
    public Optional<Tarefa> getTarefaPorId(@PathVariable Long id) {
        return tarefasRepository.findById(id);
    }

    @PostMapping
    public Tarefa criarTarefa(@RequestBody Tarefa tarefa) {
        return tarefasRepository.save(tarefa);
    }

    @PutMapping("/{id}")
    public Tarefa atualizarTarefa(@PathVariable Long id, @RequestBody Tarefa tarefaAtualizada) {
        return tarefasRepository.findById(id).map(tarefa -> {
            tarefa.setNome(tarefaAtualizada.getNome());
            tarefa.setDataEntrega(tarefaAtualizada.getDataEntrega());
            tarefa.setResponsavel(tarefaAtualizada.getResponsavel());
            return tarefasRepository.save(tarefa);
        }).orElseGet(() -> {
            tarefaAtualizada.setId(id);
            return tarefasRepository.save(tarefaAtualizada);
        });
    }

    @DeleteMapping("/{id}")
    public void removerTarefa(@PathVariable Long id) {
        tarefasRepository.deleteById(id);
    }
}