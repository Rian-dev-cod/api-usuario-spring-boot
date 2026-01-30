package br.com.usuario.rian.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import br.com.usuario.rian.dto.UsuarioRequestDTO;
import br.com.usuario.rian.dto.UsuarioResponseDTO;
import br.com.usuario.rian.service.UsuarioService;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/usuario")
@RequiredArgsConstructor
public class UsuarioController {

	@Autowired
	private final UsuarioService userService;
	
	
	@PostMapping
	public ResponseEntity<UsuarioResponseDTO> salvar(@RequestBody UsuarioRequestDTO usuario ){
		
		UsuarioResponseDTO response = userService.salvar(usuario);
		
		return ResponseEntity.ok(response);
	}
	
	@GetMapping
	public ResponseEntity<UsuarioResponseDTO> buscarPorId(@RequestParam Long id){
		UsuarioResponseDTO response = userService.buscarPorId(id);
		return ResponseEntity.ok(response);
	}
	
	@PutMapping
	public ResponseEntity<UsuarioResponseDTO> salvar(@RequestParam Long id,
													 @RequestBody UsuarioRequestDTO usuario ){
		
		UsuarioResponseDTO response = userService.atualizarUsuario(id, usuario);
		
		return ResponseEntity.ok(response);
	}
	
	@DeleteMapping
	public ResponseEntity<UsuarioResponseDTO> deleteId(@RequestParam Long id){
		UsuarioResponseDTO response = userService.deleteId(id);
		return ResponseEntity.ok(response);
	}
	
	
	
}
