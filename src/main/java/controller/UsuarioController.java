package controller;

import model.Usuario;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import service.UsuarioService;

import java.util.List;

@RestController
@RequestMapping("/usuario")
public class UsuarioController {

        @Autowired
        private UsuarioService usuarioService;

        @PostMapping
        public Usuario criarUsuario(@RequestBody Usuario usuario) {
            return usuarioService.salvar(usuario);
        }

        @GetMapping
        public List<Usuario> listarUsuarios() {
            return usuarioService.buscarTodos();
        }

        @GetMapping("/{id}")
        public Usuario buscarPorId(@PathVariable String id) {
            return usuarioService.buscarPorId(id);
        }

        @PutMapping("/{id}")
        public Usuario atualizarUsuario(@PathVariable String id, @RequestBody Usuario usuarioAtualizado) {
            return usuarioService.atualizar(id, usuarioAtualizado);
        }

        @DeleteMapping("/{id}")
        public void deletarUsuario(@PathVariable String id) {
            usuarioService.deletar(id);
        }
    }
