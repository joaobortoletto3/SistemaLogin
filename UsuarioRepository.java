package com.sistemalogin.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sistemalogin.Entity.Usuario;

public interface UsuarioRepository 
		extends JpaRepository<Usuario, Long> {

Usuario findByEmail(String email);
}
