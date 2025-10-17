package com.example.demo.usuario;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/api/usuarios")
@AllArgsConstructor
@RestController
public class UsuarioController {

    private final UsuarioRepository repository;

    @GetMapping ("/{id}")
    public ResponseEntity<usuario> getUsuario (@PathVariable Long id){
        usuario u = repository.findById(id).orElse(null) ;
        return ( u == null) ? ResponseEntity.notFound().build() : ResponseEntity.ok(u);
    }

    @GetMapping("/todos")
    public ResponseEntity<List<usuario>> getUsuarios(){
        return ResponseEntity.ok(
                repository.findAll()
        );
    }

    @DeleteMapping("/delete/{id}")

    public ResponseEntity deleteusuario(@PathVariable Long id){
        repository.deleteById(id);
        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @PostMapping
    public ResponseEntity<usuario> crear (@Valid @RequestBody usuario u) {
        return ResponseEntity.status(HttpStatus.CREATED). body(
                repository.save(u)
        );
    }

    @PutMapping ("/{id}")
    public ResponseEntity<usuario> actualizar (@Valid @RequestBody usuario u, @PathVariable Long id) {
        return ResponseEntity.status(HttpStatus.CREATED). body(
                repository.findById(id).map(usuario -> {
                    usuario.setEmail(u.getEmail());
                    usuario.setPassword(u.getPassword());
                    return repository.save(usuario);
                }).orElse(null)
        );
    }
}
