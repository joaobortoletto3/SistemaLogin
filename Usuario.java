package com.sistemalogin.Entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class Usuario {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	
	private String nome;
	
	@Column(unique = true)
	private String email;
	 
	private String senha;
}