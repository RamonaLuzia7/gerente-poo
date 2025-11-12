package com.senai.backend.gerente;

@RestController
@RequestMapping("/usuario")
public class UsuarioController {
   
    @Autowired
    private UsuarioService usuario;

    @GetMapping("/teste")
    public String teste() {
        return "Consegui!";
    }

    @PostMapping("/salvar")
    public Usuario salvar(@RequestBody Usuario usuario) {
        return usuarioService.salvar(usuario);
    }
}
