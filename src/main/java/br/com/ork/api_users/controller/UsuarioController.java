package br.com.ork.api_users.controller;

import br.com.ork.api_users.dto.UsuarioDto;
import br.com.ork.api_users.service.UsuarioService;
import org.springframework.beans.factory.ListableBeanFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;


@RestController
public class UsuarioController {



    @Autowired
    private UsuarioService usuarioService;

    @PostMapping("/usuario")
    public  ResponseEntity<UsuarioDto> criaUsuario(@RequestBody UsuarioDto dto){
        dto = this.usuarioService.salvaUsuario(dto);

        return new ResponseEntity<>(dto, HttpStatus.OK);
    }


    @GetMapping("/usuario/{id}")
    public ResponseEntity<UsuarioDto> retornaUsuarios(@PathVariable Long id){

        UsuarioDto dto = this.usuarioService.retornaUsuarioPeloId(id);

        return new ResponseEntity<>(dto, HttpStatus.OK);
    }


    @GetMapping("/usuario")
    public ResponseEntity<List<UsuarioDto>> retornaUsuarios(){
        List<UsuarioDto> users = this.usuarioService.retornaUsuarios();
        return new ResponseEntity<>(users, HttpStatus.OK);
    }


    @DeleteMapping("/usuario")
    public ResponseEntity<String> deletaUsuarios(){
        this.usuarioService.deletaUsuarios();
        return new ResponseEntity<>("usuarios deletados", HttpStatus.OK);
    }

    @DeleteMapping("/usuario/{id}")
    public ResponseEntity<String> deletarUsuarioPeloId(@PathVariable Long id){
         this.usuarioService.deletarUsuarioPeloId(id);
        return new ResponseEntity<>(String.format("usuario {} deletado", id), HttpStatus.OK);
    }

    @PutMapping("/usuario/{id}")
    public ResponseEntity<String> deletarUsuarioPeloId(@PathVariable Long id, @RequestBody UsuarioDto dto){
        this.usuarioService.atualizaUsuario(id, dto);
        return new ResponseEntity<>(String.format("usuario {} deletado", id), HttpStatus.OK);
    }







}
