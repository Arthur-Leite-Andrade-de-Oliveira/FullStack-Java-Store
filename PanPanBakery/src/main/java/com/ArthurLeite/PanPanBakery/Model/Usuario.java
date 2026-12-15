package com.ArthurLeite.PanPanBakery.Model;

import java.time.LocalDate;
import java.util.Objects;

import com.ArthurLeite.PanPanBakery.Enum.TipoUsuario;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

@Entity
public class Usuario {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@NotBlank
	private String nome;
	
	@NotBlank
	@Email
	@Column(unique = true)
	private String email;
	
	@NotBlank
	private String senha;
	
	@Enumerated(EnumType.STRING)
	private TipoUsuario tipoUsuario;
	
	private LocalDate dataConta = LocalDate.now();
	
	

	

	public Usuario() {
		super();
	}



	public Usuario(Long id, String nome, String email, String senha, TipoUsuario tipoUsuario) {
	    this.id = id;
	    this.nome = nome;
	    this.email = email;
	    this.senha = senha;
	    this.tipoUsuario = tipoUsuario;
	}



	public Long getId() {
		return id;
	}



	public void setId(Long id) {
		this.id = id;
	}



	public String getNome() {
		return nome;
	}



	public void setNome(String nome) {
		this.nome = nome;
	}



	public String getEmail() {
		return email;
	}



	public void setEmail(String email) {
		this.email = email;
	}



	public String getSenha() {
		return senha;
	}



	public void setSenha(String senha) {
		this.senha = senha;
	}


	public TipoUsuario getTipoUsuario() {
	    return tipoUsuario;
	}

	public void setTipoUsuario(TipoUsuario tipoUsuario) {
	    this.tipoUsuario = tipoUsuario;
	}

	public LocalDate getDataConta() {
		return dataConta;
	}



	public void setDataConta(LocalDate dataConta) {
		this.dataConta = dataConta;
	}



	@Override
	public int hashCode() {
		return Objects.hash(dataConta, email, id, nome, senha, tipoUsuario);
	}



	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Usuario other = (Usuario) obj;
		return Objects.equals(dataConta, other.dataConta) && Objects.equals(email, other.email)
				&& Objects.equals(id, other.id) && Objects.equals(nome, other.nome)
				&& Objects.equals(senha, other.senha) && tipoUsuario == other.tipoUsuario;
	}



	
	

}
