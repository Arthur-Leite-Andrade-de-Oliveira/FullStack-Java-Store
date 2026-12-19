package com.ArthurLeite.PanPanBakery.Controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.ArthurLeite.PanPanBakery.Config.SecurityConfig;
import com.ArthurLeite.PanPanBakery.Enum.TipoUsuario;
import com.ArthurLeite.PanPanBakery.Model.Usuario;
import com.ArthurLeite.PanPanBakery.Repository.UsuarioRepository;

import jakarta.validation.Valid;

@Controller
public class UsuarioController {
	
	private Usuario usuario;
	private UsuarioRepository usuarioRepository;
	private SecurityConfig securityConfig;
	private TipoUsuario tipoUsuario;
	
	
	public UsuarioController() {
		super();
	}


	@GetMapping("/usuarios")
	public List<Usuario> getUsuarios(){
		return usuarioRepository.findAll();
	}
	
	@GetMapping("usuario/${email}")
	public Usuario getUsuarioByEmail(@PathVariable String email) {
		usuario = usuarioRepository.findByEmail(email).get();
		return usuario;
	}
	
	@PostMapping("/cliente")
	public void postCliente(@Valid @ModelAttribute Usuario usuario) {
		
		usuario.setTipoUsuario(tipoUsuario.CLIENTE);
		usuario.setSenha(securityConfig.passwordEncoder().encode(usuario.getSenha()));
		
		usuarioRepository.save(usuario);
	}
	
	@PostMapping("/funcionario")
	public void postFuncionario(@Valid @ModelAttribute Usuario funcionario) {
		
		funcionario.setTipoUsuario(tipoUsuario.FUNCIONARIO);
		funcionario.setSenha(securityConfig.passwordEncoder().encode(funcionario.getSenha()));
		
		usuarioRepository.save(funcionario);
	}
	
	
	
}
