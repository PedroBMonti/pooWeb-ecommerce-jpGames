package model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "usuario")
@Schema(description = "Entidade que representa um usuário do sistema")
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "Identificador único do usuário", example = "1")
    private int id;

    @NotBlank(message = "não pode ficar em branco")
    @Size(max = 100, message = "deve ter no máximo 100 caracteres")
    @Column(nullable = false, length = 100)
    @Schema(description = "Nome completo do usuário", example = "João Pedro")
    private String nome;

    @NotBlank(message = "não pode ficar em branco")
    @Email(message = "deve ser um email válido")
    @Size(max = 100, message = "deve ter no máximo 100 caracteres")
    @Column(nullable = false, unique = true, length = 100)
    @Schema(description = "E-mail de acesso do usuário", example = "joao@email.com")
    private String email;

    @NotBlank(message = "não pode ficar em branco")
    @Size(max = 100, message = "deve ter no máximo 100 caracteres")
    @Column(nullable = false, length = 100)
    @Schema(description = "Senha do usuário", example = "123456")
    private String senha;

    @NotBlank(message = "não pode ficar em branco")
    @Size(max = 20, message = "deve ter no máximo 20 caracteres")
    @Column(nullable = false, length = 20)
    @Schema(description = "Perfil de acesso (cliente ou admin)", example = "cliente")
    private String perfil;

    @Size(max = 50, message = "deve ter no máximo 50 caracteres")
    @Schema(description = "Apelido público do usuário", example = "JPMonti")
    private String apelido;

    @Size(max = 255, message = "deve ter no máximo 255 caracteres")
    @Column(name = "foto_url")
    @Schema(description = "Caminho ou URL do avatar do usuário", example = "img/avatar1.png")
    private String fotoUrl;

    public Usuario() {
    }

    public Usuario(int id, String nome, String email, String senha, String perfil, String apelido, String fotoUrl) {
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.senha = senha;
        this.perfil = perfil;
        this.apelido = apelido;
        this.fotoUrl = fotoUrl;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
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

    public String getPerfil() {
        return perfil;
    }

    public void setPerfil(String perfil) {
        this.perfil = perfil;
    }

    public String getApelido() {
        return apelido;
    }

    public void setApelido(String apelido) {
        this.apelido = apelido;
    }

    public String getFotoUrl() {
        return fotoUrl;
    }

    public void setFotoUrl(String fotoUrl) {
        this.fotoUrl = fotoUrl;
    }
}
