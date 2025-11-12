package com.senai.backend.gerente;

@Service
public class TarefaService {
   
    @Autowired
    private TarefaRepository tarefaRepository;

    public Tarefa salvar(Tarefa tarefa) {
        return tarefaRepository.save(tarefa);
    }
}