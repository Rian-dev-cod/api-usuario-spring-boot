package br.com.usuario.rian.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.usuario.rian.model.Usuario;


public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

}
