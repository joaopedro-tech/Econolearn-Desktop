package br.edu.tds.econolearn;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

/**
 * @author Joao Pedro Moraes da Silva
 */
public class CursoDAO {

    // Cadastra cursos
    public void cadastrar(Curso curso) {
        String sql = "INSERT INTO cursos (nome, descricao, icone_url) VALUES (?,?,?)";
        try (Connection conn = Conexao.conectar()) {
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, curso.getNome());
            stmt.setString(2, curso.getDescricao());
            stmt.setString(3, curso.getIcone_url());
            stmt.executeUpdate();
            System.out.println("Curso '" + curso.getNome() + "' cadastrado com sucesso!");
        } catch (Exception e) {
            System.out.println("Erro ao cadastrar curso: " + e.getMessage());
        }
    }

    // Atualiza cursos
    public void atualizar(Curso c) {
        String sql = "UPDATE cursos SET nome=?, descricao=?, icone_url=? WHERE id=?";
        try (Connection conn = Conexao.conectar(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, c.getNome());
            stmt.setString(2, c.getDescricao());
            stmt.setString(3, c.getIcone_url());
            stmt.setInt(4, c.getId()); 
            
            stmt.executeUpdate();
            System.out.println("Curso '" + c.getNome() + "' atualizado com sucesso!");
        } catch (Exception e) {
            System.out.println("Erro ao atualizar curso: " + e.getMessage());
        }
    }

    // Busca todos os cursos do banco de dados (NOVO)
    public List<Curso> listarCursos() {
        List<Curso> lista = new ArrayList<>();
        String sql = "SELECT * FROM cursos";
        
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                Curso c = new Curso();
                c.setId(rs.getInt("id"));
                c.setNome(rs.getString("nome"));
                c.setDescricao(rs.getString("descricao"));
                c.setIcone_url(rs.getString("icone_url"));
                lista.add(c);
            }
        } catch (Exception e) {
            System.out.println("Erro ao listar cursos: " + e.getMessage());
        }
        return lista;
    }

    // Exclui um curso do banco de dados (NOVO)
    public void excluir(int id) {
        String sql = "DELETE FROM cursos WHERE id = ?";
        try (Connection conn = Conexao.conectar(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
            System.out.println("Curso com ID " + id + " excluído com sucesso!");
        } catch (Exception e) {
            System.out.println("Erro ao excluir curso: " + e.getMessage());
        }
    }
}