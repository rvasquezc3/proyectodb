package com.dbproject.db.service;

import com.dbproject.db.Entity.UsuarioEntity;
import com.dbproject.db.Repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional; // Para manejar la posibilidad de que un usuario no exista

@Service // Indica que esta clase es un componente de servicio de Spring
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    @Autowired // Inyecta el UsuarioRepository
    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    // Método para obtener todos los usuarios
    public List<UsuarioEntity> getAllUsuarios() {
        return usuarioRepository.findAll();
    }

    // Método para obtener un usuario por su ID
    public Optional<UsuarioEntity> getUsuarioById(Long id) {
        return usuarioRepository.findById(id);
    }

    // Método para guardar/actualizar un usuario
    public UsuarioEntity saveUsuario(UsuarioEntity usuario) {
        // Aquí podrías añadir lógica de negocio, por ejemplo, validaciones antes de guardar
        // if (usuario.getEmail() == null || !isValidEmail(usuario.getEmail())) {
        //     throw new IllegalArgumentException("Email inválido");
        // }
        return usuarioRepository.save(usuario);
    }

    // Método para eliminar un usuario por su ID
    public void deleteUsuario(Long id) {
        usuarioRepository.deleteById(id);
    }

    // Método para buscar un usuario por email (usando el método personalizado del Repository)
    public UsuarioEntity getUsuarioByEmail(String email) {
        return usuarioRepository.findByEmail(email);
    }

    // Nuevo: autenticar por email y contraseña (devuelve Optional con el usuario si coincide)
    public Optional<UsuarioEntity> authenticate(String email, String password) {
        if (email == null || password == null) {
            return Optional.empty();
        }
        UsuarioEntity usuario = usuarioRepository.findByEmail(email);
        if (usuario != null) {
            // Comparación simple en texto plano; en producción use hashing (BCrypt).
            try {
                if (password.equals(usuario.getPassword())) {
                    return Optional.of(usuario);
                }
            } catch (Exception ignored) {}
        }
        return Optional.empty();
    }

    // Método para actualizar un usuario existente
    public UsuarioEntity updateUsuario(Long id, UsuarioEntity usuarioDetails) {
        Optional<UsuarioEntity> optionalUsuario = usuarioRepository.findById(id);
        if (optionalUsuario.isPresent()) {
            UsuarioEntity existingUsuario = optionalUsuario.get();
            existingUsuario.setIdRole(usuarioDetails.getIdRole());
            existingUsuario.setNombre(usuarioDetails.getNombre());
            existingUsuario.setApellido(usuarioDetails.getApellido());
            existingUsuario.setEmail(usuarioDetails.getEmail());
            existingUsuario.setTelefono(usuarioDetails.getTelefono());
            existingUsuario.setDireccion(usuarioDetails.getDireccion());
            existingUsuario.setFechaNacimiento(usuarioDetails.getFechaNacimiento());
            existingUsuario.setTipoUsuario(usuarioDetails.getTipoUsuario());
            existingUsuario.setFechaRegistro(usuarioDetails.getFechaRegistro());
            // Añadimos actualización de contraseña si se proporciona
            existingUsuario.setPassword(usuarioDetails.getPassword());
            // Nota: idUsuario no se actualiza, ya que es la PK
            return usuarioRepository.save(existingUsuario);
        } else {
            // Podrías lanzar una excepción o devolver null, dependiendo de tu lógica
            throw new RuntimeException("Usuario no encontrado con ID: " + id);
        }
    }
}