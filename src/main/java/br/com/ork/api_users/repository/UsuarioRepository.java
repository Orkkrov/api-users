package br.com.ork.api_users.repository;

import br.com.ork.api_users.entity.UsuarioEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<UsuarioEntity, Long> {
    boolean findByCpf(String cpf);
}
