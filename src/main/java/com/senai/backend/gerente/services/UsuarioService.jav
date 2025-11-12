package com.senai.backend.gerente;

@Service
public class UsuarioService {
   
    @Autowired
    private UsuarioRepository usuarioRepository;

    public Usuario salvar(Usuario usuario) {
        return usuarioRepository.save(usuario);
    }
}