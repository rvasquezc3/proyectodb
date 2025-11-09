package com.dbproject.db.controller;

import com.dbproject.db.Entity.UsuarioEntity;
import com.dbproject.db.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.dbproject.db.dto.LoginRequest;
import java.util.List;
import java.util.Optional;

@RestController // Indica que esta clase es un controlador REST
@RequestMapping("/api/usuarios") // Define el prefijo de URL para todos los endpoints en este controlador
public class UsuarioController {

    private final UsuarioService usuarioService;

    @Autowired
    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    // Endpoint para obtener todos los usuarios
    // GET /api/usuarios
    @GetMapping
    public ResponseEntity<List<UsuarioEntity>> getAllUsuarios() {
        List<UsuarioEntity> usuarios = usuarioService.getAllUsuarios();
        return new ResponseEntity<>(usuarios, HttpStatus.OK);
    }

    // Endpoint para obtener un usuario por su ID
    // GET /api/usuarios/{id}
    @GetMapping("/{id}")
    public ResponseEntity<UsuarioEntity> getUsuarioById(@PathVariable("id") Long id) {
        Optional<UsuarioEntity> usuario = usuarioService.getUsuarioById(id);
        return usuario.map(value -> new ResponseEntity<>(value, HttpStatus.OK))
                      .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    // Endpoint para crear un nuevo usuario
    // POST /api/usuarios
    @PostMapping
    public ResponseEntity<UsuarioEntity> createUsuario(@RequestBody UsuarioEntity usuario) {
        UsuarioEntity newUsuario = usuarioService.saveUsuario(usuario);
        // No devolver la contraseña al cliente
        newUsuario.setPassword(null);
        return new ResponseEntity<>(newUsuario, HttpStatus.CREATED);
    }

    // Endpoint para actualizar un usuario existente
    // PUT /api/usuarios/{id}
    @PutMapping("/{id}")
    public ResponseEntity<UsuarioEntity> updateUsuario(@PathVariable("id") Long id, @RequestBody UsuarioEntity usuarioDetails) {
        try {
            UsuarioEntity updatedUsuario = usuarioService.updateUsuario(id, usuarioDetails);
            // No devolver la contraseña al cliente
            updatedUsuario.setPassword(null);
            return new ResponseEntity<>(updatedUsuario, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND); // O un mensaje de error más específico
        }
    }

    // Nuevo endpoint: login por email y password
    // POST /api/usuarios/login
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        Optional<UsuarioEntity> usuarioOpt = usuarioService.authenticate(request.getEmail(), request.getPassword());
        if (usuarioOpt.isPresent()) {
            UsuarioEntity usuario = usuarioOpt.get();
            usuario.setPassword(null); // no devolver contraseña
            return ResponseEntity.ok(usuario);
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Credenciales inválidas");
        }
    }

    // Endpoint para eliminar un usuario por su ID
    // DELETE /api/usuarios/{id}
    @DeleteMapping("/{id}")
        public ResponseEntity<?> deleteUsuario(@PathVariable("id") Long id) {
            try {
                usuarioService.deleteUsuario(id);
                return ResponseEntity.ok().body("Usuario eliminado correctamente");
            } catch (DataIntegrityViolationException e) {
                return ResponseEntity.status(HttpStatus.CONFLICT)
                        .body("No se puede eliminar el usuario porque tiene registros relacionados en otras tablas");
            } catch (Exception e) {
                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                        .body("Error al eliminar usuario: " + e.getMessage());
            }
        }

    // Endpoint para obtener un usuario por su email
    // GET /api/usuarios/email/{email}
    @GetMapping("/email/{email}")
    public ResponseEntity<UsuarioEntity> getUsuarioByEmail(@PathVariable("email") String email) {
        UsuarioEntity usuario = usuarioService.getUsuarioByEmail(email);
        if (usuario != null) {
            return new ResponseEntity<>(usuario, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}