package bryan.david.sagsa.security;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;


public class UserSpringSecurity implements UserDetails {

    private final Long id;
    private final String email;
    private final String senha;
    private final Collection<? extends GrantedAuthority> authorities;

    public UserSpringSecurity(Long id, String email, String senha, String perfilNome) {
        this.id = id;
        this.email = email;
        this.senha = senha;

        // Define uma role padrão caso o perfil venha nulo ou em branco
        String role = (perfilNome != null && !perfilNome.isBlank()) ? perfilNome.trim() : "ROLE_DOCENTE";

        // Garante o prefixo "ROLE_" exigido pelo Spring Security sem duplicá-lo
        if (!role.startsWith("ROLE_")) {
            role = "ROLE_" + role;
        }

        this.authorities = List.of(new SimpleGrantedAuthority(role));
    }

    // Retorna o ID do usuário para uso interno na aplicação (ex: auditoria ou filtros)
    public Long getId() {
        return id;
    }

    // O e-mail é utilizado como identificador único (username) na autenticação
    @Override
    public String getUsername() {
        return email;
    }

    // Retorna a senha criptografada (BCrypt) armazenada no banco
    @Override
    public String getPassword() {
        return senha;
    }

    // Retorna as permissões/perfis atribuídos ao usuário
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return authorities;
    }

    // Controles de estado da conta (todos ativos por padrão no sistema)
    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }
}