package br.com.ork.api_users.service;

import br.com.ork.api_users.dto.UsuarioDto;
import br.com.ork.api_users.entity.UsuarioEntity;
import br.com.ork.api_users.exception.UsuarioExistenteException;
import br.com.ork.api_users.exception.UsuarioInexistenteException;
import br.com.ork.api_users.repository.UsuarioRepository;
import org.assertj.core.internal.bytebuddy.dynamic.DynamicType;
import org.junit.Assert;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import javax.swing.text.html.Option;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@ExtendWith(MockitoExtension.class)
class UsuarioServiceTest {

    @Mock
    private UsuarioRepository usuarioRepository;

    @InjectMocks
    private UsuarioService usuarioService;


    @Test
    void deveSalvarUsuario() {
        UsuarioDto dto = new UsuarioDto();
        UsuarioEntity user = new UsuarioEntity();

        dto.setNome("teste");
        dto.setSenha("teste123");
        dto.setEmail("teste@");
        dto.setCpf("333");
        dto.setPlanoId(0);
        dto.setAtivo(true);


        user.setId(1l);
        user.setData_cadastro(LocalDateTime.now());

        Mockito.when(usuarioRepository.save(Mockito.any(UsuarioEntity.class))).thenReturn(user);

        dto = this.usuarioService.salvaUsuario(dto);

        Assertions.assertEquals(dto.getId(), 1l);
    }

    @Test
    void naoDeveSalvarUsuario() {
        UsuarioDto dto = new UsuarioDto();
        UsuarioDto dto2 = new UsuarioDto();

        dto.setNome("teste");
        dto.setSenha("teste123");
        dto.setEmail("teste@");
        dto.setCpf("333");
        dto.setPlanoId(0);
        dto.setAtivo(true);


        dto2.setNome("teste");
        dto2.setSenha("teste123");
        dto2.setEmail("teste@");
        dto2.setCpf("333");
        dto2.setPlanoId(0);
        dto2.setAtivo(true);

        Mockito.when(this.usuarioRepository.findByCpf(Mockito.any())).thenReturn(dto2.getCpf().equals(dto.getCpf()));


        Assertions.assertThrows(UsuarioExistenteException.class, () -> this.usuarioService.salvaUsuario(dto));


    }


    @Test
    void retornaUsuarios() {
        List<UsuarioDto> users = new ArrayList<>();
        List<UsuarioEntity> entities = Arrays.asList(
                new UsuarioEntity(
                        1l, "teste1", "senhateste1", "teste@1", "3333", LocalDateTime.now(), 0, false
                ), new UsuarioEntity(
                        2l, "teste2", "senhateste12", "teste@12", "33334", LocalDateTime.now(), 0, false
                )
        );


        Mockito.when(this.usuarioRepository.findAll()).thenReturn(entities);

        users = this.usuarioService.retornaUsuarios();

        Assertions.assertEquals(users.size(), entities.size());
    }


    @Test
    void naoDeveRetornarUsuarios() {
        List<UsuarioDto> users = new ArrayList<>();
        List<UsuarioEntity> entities = Arrays.asList(new UsuarioEntity(), new UsuarioEntity());


        Mockito.when(this.usuarioRepository.findAll()).thenReturn(entities);

        users = this.usuarioService.retornaUsuarios();

        Assertions.assertEquals(users.size(), 0);
    }

    @Test
    void deveRetornaUsuarioPeloId() {
        Optional<UsuarioEntity> usuario = Optional.of(new UsuarioEntity());

        Mockito.when(this.usuarioRepository.findById(1L)).thenReturn(usuario);

      UsuarioDto usuario1 = this.usuarioService.retornaUsuarioPeloId(1l);

      Assertions.assertEquals(usuario1.getId(), usuario.get().getId());
    }



    @Test
    void naoDeveRetornaUsuarioPeloId() {
        Optional<UsuarioEntity> usuario = Optional.of(new UsuarioEntity());

        Mockito.when(this.usuarioRepository.findById(1L)).thenReturn(null);



        Assertions.assertThrows(UsuarioInexistenteException.class, ()-> this.usuarioService.retornaUsuarioPeloId(1l));
    }
}
