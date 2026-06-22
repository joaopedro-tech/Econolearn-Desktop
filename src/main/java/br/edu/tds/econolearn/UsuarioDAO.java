package br.edu.tds.econolearn;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

/**
 *
 * @author Joao Pedro Moraes da Silva
 */
public class UsuarioDAO {

    //Cadastra usuários
    public void cadastrar(Usuario usuario) {
        String sql = "INSERT INTO usuarios (nomeCompleto, nomeUsuario, email, senha, cpf, role) VALUES (?,?,?,?,?,?)";
        try (Connection conn = Conexao.conectar()) {
            PreparedStatement stmt = conn.prepareCall(sql);
            stmt.setString(1, usuario.getNomeCompleto());
            stmt.setString(2, usuario.getNomeUsuario());
            stmt.setString(3, usuario.getEmail());
            stmt.setString(4, usuario.getSenha());
            stmt.setString(5, usuario.getCpf());
            stmt.setString(6, usuario.getRole());
            stmt.executeUpdate();
            System.out.println("Usuário " + usuario.getNomeCompleto() + " foi cadastrado com sucesso!");
        } catch (Exception e) {
            System.out.println("Erro ao cadastrar: " + e.getMessage());
        }
    }

    //Testa o login de usuário (valida apenas se as credenciais estão certas)
    public boolean login(String email, String senha) {
        System.out.println("email: " + email);
        System.out.println("senha: " + senha);
        String sql = "SELECT * FROM usuarios WHERE email = ? AND senha = ?";
        try (Connection conn = Conexao.conectar(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, email);
            stmt.setString(2, senha);
            ResultSet rs = stmt.executeQuery();
            return rs.next();
        } catch (Exception e) {
            System.out.println("Erro no Login: " + e.getMessage());
            return false;
        }
    }

    // Busca a role do usuário no banco de dados
    public String buscarRole(String email) {
        String sql = "SELECT role FROM usuarios WHERE email = ?";
        try (Connection conn = Conexao.conectar(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, email);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getString("role");
            }
        } catch (Exception e) {
            System.out.println("Erro ao buscar role: " + e.getMessage());
        }
        return "Voce nao tem permissaoê";
    }

   void atualizar(Usuario u) {
        // Mudamos o final para WHERE id = ?
        String sql = "UPDATE usuarios SET nomeCompleto=?, nomeUsuario=?, email=?, senha=?, cpf=?, role=? WHERE id=?";
        try (Connection conn = Conexao.conectar(); PreparedStatement stmt = conn.prepareStatement(sql)){
            
            stmt.setString(1, u.getNomeCompleto());
            stmt.setString(2, u.getNomeUsuario());
            stmt.setString(3, u.getEmail());
            stmt.setString(4, u.getSenha());
            stmt.setString(5, u.getCpf());
            stmt.setString(6, u.getRole());
            stmt.setInt(7, u.getId()); // Passa o ID guardado no objeto
            
            stmt.executeUpdate();
            System.out.println("Usuário " + u.getNomeCompleto() + " foi atualizado com sucesso!");
        } catch (Exception e) {
            System.out.println("Erro ao atualizar: " + e.getMessage());
        }
    }
}