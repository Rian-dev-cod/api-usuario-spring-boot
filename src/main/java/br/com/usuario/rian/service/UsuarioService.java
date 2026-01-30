package br.com.usuario.rian.service;

import org.springframework.stereotype.Service;

import br.com.usuario.rian.dto.UsuarioRequestDTO;
import br.com.usuario.rian.dto.UsuarioResponseDTO;
import br.com.usuario.rian.model.Usuario;
import br.com.usuario.rian.repository.UsuarioRepository;
import lombok.Builder;

@Service
public class UsuarioService {

	private final UsuarioRepository userRepository;
	
	public UsuarioService(UsuarioRepository userRepository) {
		this.userRepository = userRepository;
	}
	
	public UsuarioResponseDTO salvar(UsuarioRequestDTO usuario) {
		
		Usuario user = Usuario.builder()
				.nome(usuario.getNome())
				.email(usuario.getEmail())
				.senha(usuario.getSenha())
				.build();
		
		Usuario userSalvar = userRepository.saveAndFlush(user);
		
		return new UsuarioResponseDTO(
				userSalvar.getId(),
				userSalvar.getNome(),
				userSalvar.getEmail()
				);
	};
	
	
	public UsuarioResponseDTO buscarPorId(Long id) {
		
		Usuario userSalvar = userRepository.findById(id).orElseThrow( 
				() -> new RuntimeException("Usuario não encontrado!") 
				
				);
		
		return new UsuarioResponseDTO(
				userSalvar.getId(),
				userSalvar.getNome(),
				userSalvar.getEmail()
				);
		
	}
	
	
	public UsuarioResponseDTO atualizarUsuario(Long id, UsuarioRequestDTO usuario) {
		
		Usuario usuarioEntity = userRepository.findById(id).orElseThrow( 
				() -> new RuntimeException("Usuario não encontrado!") 
				
				);
		
		usuarioEntity = Usuario.builder()
				.id(usuarioEntity.getId())
				.nome(usuario.getNome() != null ? usuario.getNome() : usuarioEntity.getNome())
				.email(usuario.getEmail() != null ? usuario.getEmail() : usuarioEntity.getEmail())
				.senha(usuario.getSenha() != null ? usuario.getSenha() : usuarioEntity.getSenha())
				.build();
		
		userRepository.saveAndFlush(usuarioEntity);
		
		return new UsuarioResponseDTO(
				usuarioEntity.getId(),
				usuarioEntity.getNome(),
				usuarioEntity.getEmail()
				);
	}
	
	
	public UsuarioResponseDTO deleteId(Long id) {
		
		Usuario usuarioEntity = userRepository.findById(id).orElseThrow( 
				() -> new RuntimeException("Usuario não encontrado!") 
				
				);
		
		userRepository.deleteById(id);
		
		return new UsuarioResponseDTO(
				usuarioEntity.getId(),
				usuarioEntity.getNome(),
				usuarioEntity.getEmail()
				);
		
	}
	
}
