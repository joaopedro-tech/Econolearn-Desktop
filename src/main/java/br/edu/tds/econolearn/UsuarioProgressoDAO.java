package br.edu.tds.econolearn;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

/**
 *
 * @author Joao Pedro Moraes da Silva
 */
public class UsuarioProgressoDAO {

    // Cadastra o progresso do usuário
    public void cadastrar(UsuarioProgresso progresso) {
        String sql = "INSERT INTO progresso_usuarios (usuario_id, modulo_id, concluido, data_conclusao) VALUES (?,?,?,?)";
        
        // Note o uso de prepareStatement em vez de prepareCall para INSERT padrão
        try (Connection conn = Conexao.conectar(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, progresso.getUsuarioId());
            stmt.setInt(2, progresso.getModuloId());
            stmt.setBoolean(3, progresso.isConcluido());
            stmt.setTimestamp(4, progresso.getDataConclusao());
            
            stmt.executeUpdate();
            System.out.println("Progresso do módulo " + progresso.getModuloId() + " cadastrado com sucesso!");
        } catch (Exception e) {
            System.out.println("Erro ao cadastrar progresso: " + e.getMessage());
        }
    }

    // Verifica se um usuário já concluiu um módulo específico
    public boolean verificarConclusao(int usuarioId, int moduloId) {
        String sql = "SELECT concluido FROM progresso_usuarios WHERE usuario_id = ? AND modulo_id = ?";
        try (Connection conn = Conexao.conectar(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, usuarioId);
            stmt.setInt(2, moduloId);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return rs.getBoolean("concluido");
            }
        } catch (Exception e) {
            System.out.println("Erro ao verificar conclusão: " + e.getMessage());
        }
        return false;
    }

    // Atualiza os dados de um progresso existente
    public void atualizar(UsuarioProgresso progresso) {
        String sql = "UPDATE progresso_usuarios SET usuario_id=?, modulo_id=?, concluido=?, data_conclusao=? WHERE id=?";
        try (Connection conn = Conexao.conectar(); PreparedStatement stmt = conn.prepareStatement(sql)){
            
            stmt.setInt(1, progresso.getUsuarioId());
            stmt.setInt(2, progresso.getModuloId());
            stmt.setBoolean(3, progresso.isConcluido());
            stmt.setTimestamp(4, progresso.getDataConclusao());
            stmt.setInt(5, progresso.getId()); // Passa o ID para a cláusula WHERE
            
            stmt.executeUpdate();
            System.out.println("Progresso ID " + progresso.getId() + " foi atualizado com sucesso!");
        } catch (Exception e) {
            System.out.println("Erro ao atualizar progresso: " + e.getMessage());
        }
    }
}