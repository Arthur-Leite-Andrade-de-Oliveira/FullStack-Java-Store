package com.ArthurLeite.PanPanBakery.Controller;

import java.util.List;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.ArthurLeite.PanPanBakery.DTO.CadastroUsuarioDTO;
import com.ArthurLeite.PanPanBakery.Enum.TipoUsuario;
import com.ArthurLeite.PanPanBakery.Model.Usuario;
import com.ArthurLeite.PanPanBakery.Repository.UsuarioRepository;

import jakarta.validation.Valid;

@Controller
public class UsuarioController {

	private final UsuarioRepository usuarioRepository;
	private final PasswordEncoder passwordEncoder;

	public UsuarioController(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
		this.usuarioRepository = usuarioRepository;
		this.passwordEncoder = passwordEncoder;
	}
	
	@GetMapping("/cadastro")
	public String cadastro(Model model) {
	    model.addAttribute("cadastroUsuarioDTO", new CadastroUsuarioDTO());
	    return "cadastro";
	}

	@PostMapping("/cliente")
	public String postCliente(@Valid @ModelAttribute CadastroUsuarioDTO cadastroUsuarioDTO, BindingResult resultado) {

		if (resultado.hasErrors()) {
			return "cadastro";
		}

		if (usuarioRepository.existsByEmail(cadastroUsuarioDTO.getEmail())) {
			resultado.rejectValue("email", "email.duplicado", "Este e-mail já está cadastrado.");

			return "cadastro";
		}

		Usuario cliente = new Usuario();

		cliente.setNome(cadastroUsuarioDTO.getNome());
		cliente.setEmail(cadastroUsuarioDTO.getEmail());
		cliente.setSenha(passwordEncoder.encode(cadastroUsuarioDTO.getSenha()));
		cliente.setTipoUsuario(TipoUsuario.CLIENTE);

		usuarioRepository.save(cliente);

		return "redirect:/login";
	}

	@PostMapping("/funcionario")
	public String postFuncionario(@Valid @ModelAttribute CadastroUsuarioDTO cadastroUsuarioDTO, BindingResult resultado) {

		if (resultado.hasErrors()) {
			return "cadastro";
		}

		if (usuarioRepository.existsByEmail(cadastroUsuarioDTO.getEmail())) {
			resultado.rejectValue("email", "email.duplicado", "Este e-mail já está cadastrado.");

			return "cadastro";
		}

		Usuario funcionario = new Usuario();

		funcionario.setNome(cadastroUsuarioDTO.getNome());
		funcionario.setEmail(cadastroUsuarioDTO.getEmail());
		funcionario.setSenha(passwordEncoder.encode(cadastroUsuarioDTO.getSenha()));
		funcionario.setTipoUsuario(TipoUsuario.FUNCIONARIO);

		usuarioRepository.save(funcionario);

		return "redirect:/login";
	}

}
