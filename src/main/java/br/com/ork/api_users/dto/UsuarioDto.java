package br.com.ork.api_users.dto;


import java.time.LocalDateTime;

public class UsuarioDto {
    private Long id;
    private String nome;
    private String senha;
    private String email;
    private String cpf;
    private LocalDateTime data_cadastro;
    private Integer planoId;
    private boolean isAtivo;

    public UsuarioDto() {
    }

    public UsuarioDto(Long id, String nome, String senha, String email, String cpf, LocalDateTime data_cadastro, Integer planoId, boolean isAtivo) {
        this.id = id;
        this.nome = nome;
        this.senha = senha;
        this.email = email;
        this.cpf = cpf;
        this.data_cadastro = data_cadastro;
        this.planoId = planoId;
        this.isAtivo = isAtivo;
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

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public LocalDateTime getData_cadastro() {
        return data_cadastro;
    }

    public void setData_cadastro(LocalDateTime data_cadastro) {
        this.data_cadastro = data_cadastro;
    }

    public Integer getPlanoId() {
        return planoId;
    }

    public void setPlanoId(Integer planoId) {
        this.planoId = planoId;
    }

    public boolean isAtivo() {
        return isAtivo;
    }

    public void setAtivo(boolean ativo) {
        isAtivo = ativo;
    }
}
