package com.senai.backend.gerente;

@RestController
@RequestMapping("/usuario")
public class TarefaController {
   
    @Autowired
    private TarefaService tarefa;

    @GetMapping("/teste")
    public String teste() {
        return "Consegui!";
    }

    @PostMapping("/salvar")
    public Tarefa salvar(@RequestBody Tarefa Tarefa) {
        return tarefaService.salvar(tarefa);
    }
}
