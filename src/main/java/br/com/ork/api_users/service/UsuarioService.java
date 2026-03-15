package br.com.ork.api_users.service;


import br.com.ork.api_users.dto.UsuarioDto;
import br.com.ork.api_users.entity.UsuarioEntity;
import br.com.ork.api_users.exception.UsuarioExistenteException;
import br.com.ork.api_users.exception.UsuarioInexistenteException;
import br.com.ork.api_users.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;


    public UsuarioDto salvaUsuario(UsuarioDto dto){

        if (this.usuarioRepository.findByCpf(dto.getCpf())) throw new UsuarioExistenteException("usuario ja existe");

        UsuarioEntity user = new UsuarioEntity();

        user.setNome(dto.getNome());
        user.setSenha(dto.getSenha());
        user.setEmail(dto.getEmail());
        user.setCpf(dto.getCpf());
        user.setPlanoId(0);
        user.setAtivo(true);
        user.setData_cadastro(LocalDateTime.now());

        user = (UsuarioEntity) this.usuarioRepository.save(user);
        dto.setId(user.getId());
        dto.setData_cadastro(user.getData_cadastro());



        return dto;
    }

    public List<UsuarioDto> retornaUsuarios() {
        List<UsuarioDto> usuarioDtos = this.usuarioRepository.findAll()
                .stream()
                .filter(u -> u.getId() != null)
                .map(u -> new UsuarioDto(u.getId(), u.getNome(),u.getSenha(), u.getEmail(), u.getCpf(), u.getData_cadastro(), u.getPlanoId(), u.isAtivo()))
                .collect(Collectors.toList());

        return usuarioDtos;
    }

    public UsuarioDto retornaUsuarioPeloId(Long id) {
        Optional<UsuarioEntity> usuario = this.usuarioRepository.findById(id);

        if (usuario == null || !usuario.isPresent()) throw  new UsuarioInexistenteException("usuario nao existe");


        UsuarioEntity u =  usuario.get();

        return new UsuarioDto(
              u.getId(), u.getNome(),u.getSenha(), u.getEmail(), u.getCpf(), u.getData_cadastro(), u.getPlanoId(), u.isAtivo()
        );
    }

    public void deletaUsuarios() {
    }

    public void deletarUsuarioPeloId(Long id) {
    }

    public void atualizaUsuario(Long id, UsuarioDto dto) {

    }
}
