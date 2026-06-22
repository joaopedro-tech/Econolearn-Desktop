package br.edu.tds.econolearn;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class ModuloDAO {

    // Listar módulos de um curso específico (Ordenado pelo campo 'ordem')
    public List<Modulo> listarPorCurso(int cursoId) {
        List<Modulo> lista = new ArrayList<>();
        String sql = "SELECT * FROM modulos WHERE curso_id = ? ORDER BY ordem";
        
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, cursoId);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Modulo m = new Modulo();
                    m.setId(rs.getInt("id"));
                    m.setCursoId(rs.getInt("curso_id"));
                    m.setOrdem(rs.getInt("ordem"));
                    m.setTitulo(rs.getString("titulo"));
                    m.setDescricao(rs.getString("descricao"));
                    m.setVideoUrl(rs.getString("video_url"));
                    lista.add(m);
                }
            }
        } catch (Exception e) {
            System.out.println("Erro ao listar módulos: " + e.getMessage());
        }
        return lista;
    }

    // Cadastrar módulo
    public void cadastrar(Modulo m) {
        String sql = "INSERT INTO modulos (curso_id, ordem, titulo, descricao, video_url) VALUES (?,?,?,?,?)";
        try (Connection conn = Conexao.conectar(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, m.getCursoId());
            stmt.setInt(2, m.getOrdem());
            stmt.setString(3, m.getTitulo());
            stmt.setString(4, m.getDescricao());
            stmt.setString(5, m.getVideoUrl());
            stmt.executeUpdate();
        } catch (Exception e) {
            System.out.println("Erro ao cadastrar módulo: " + e.getMessage());
        }
    }

    // Atualizar módulo
    public void atualizar(Modulo m) {
        String sql = "UPDATE modulos SET ordem=?, titulo=?, descricao=?, video_url=? WHERE id=?";
        try (Connection conn = Conexao.conectar(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, m.getOrdem());
            stmt.setString(2, m.getTitulo());
            stmt.setString(3, m.getDescricao());
            stmt.setString(4, m.getVideoUrl());
            stmt.setInt(5, m.getId());
            stmt.executeUpdate();
        } catch (Exception e) {
            System.out.println("Erro ao atualizar módulo: " + e.getMessage());
        }
    }

    // Excluir módulo
    public void excluir(int id) {
        String sql = "DELETE FROM modulos WHERE id = ?";
        try (Connection conn = Conexao.conectar(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        } catch (Exception e) {
            System.out.println("Erro ao excluir módulo: " + e.getMessage());
        }
    }

    // Verifica se uma ordem já está em uso por outro módulo no mesmo curso
    public boolean ordemJaExiste(int cursoId, int ordem, int moduloIdIgnorado) {
        String sql = "SELECT COUNT(*) FROM modulos WHERE curso_id = ? AND ordem = ? AND id != ?";
        
        try (Connection conn = Conexao.conectar(); 
             PreparedStatement stmt = conn.prepareStatement(sql)) {
             
            stmt.setInt(1, cursoId);
            stmt.setInt(2, ordem);
            stmt.setInt(3, moduloIdIgnorado);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        } catch (Exception e) {
            System.out.println("Erro ao verificar ordem duplicada: " + e.getMessage());
        }
        return false;
    }
}