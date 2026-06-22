package br.edu.tds.econolearn;

import java.io.IOException;
import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

public class TelaGerenciamentoUsuarioProgressoController implements Initializable {

    @FXML
    private TableView<UsuarioProgresso> tabelaProgresso;

    @FXML
    private TableColumn<UsuarioProgresso, String> colNomeUsuario;

    @FXML
    private TableColumn<UsuarioProgresso, String> colNomeModulo;

    @FXML
    private TableColumn<UsuarioProgresso, Boolean> colConcluido;

    @FXML
    private TableColumn<UsuarioProgresso, Timestamp> colDataConclusao;
    
    @FXML
    private Button btnVoltar;

    private Integer usuarioFiltroId = null;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // Mapeando as colunas para as variáveis do Modelo
        colNomeUsuario.setCellValueFactory(new PropertyValueFactory<>("nomeUsuario"));
        colNomeModulo.setCellValueFactory(new PropertyValueFactory<>("nomeModulo"));
        colConcluido.setCellValueFactory(new PropertyValueFactory<>("concluido"));
        colDataConclusao.setCellValueFactory(new PropertyValueFactory<>("dataConclusao"));

        carregarProgressos();
    }

    public void setUsuarioFiltro(int id) {
        this.usuarioFiltroId = id;
        carregarProgressos();
    }

   private void carregarProgressos() {
        ObservableList<UsuarioProgresso> listaProgresso = FXCollections.observableArrayList();

        // Fazendo JOIN com as tabelas de usuarios e modulos (agora usando m.titulo)
        String sql;
        if (usuarioFiltroId != null) {
            sql = "SELECT p.*, u.nomeUsuario AS nome_usuario, m.titulo AS nome_modulo " +
                  "FROM progresso_usuarios p " +
                  "JOIN usuarios u ON p.usuario_id = u.id " +
                  "JOIN modulos m ON p.modulo_id = m.id " +
                  "WHERE p.usuario_id = ?";
        } else {
            sql = "SELECT p.*, u.nomeUsuario AS nome_usuario, m.titulo AS nome_modulo " +
                  "FROM progresso_usuarios p " +
                  "JOIN usuarios u ON p.usuario_id = u.id " +
                  "JOIN modulos m ON p.modulo_id = m.id";
        }

        try (Connection conn = Conexao.conectar()) {
            PreparedStatement stmt = conn.prepareStatement(sql);
            
            if (usuarioFiltroId != null) {
                stmt.setInt(1, usuarioFiltroId);
            }

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                UsuarioProgresso p = new UsuarioProgresso();
                
                p.setId(rs.getInt("id")); 
                p.setUsuarioId(rs.getInt("usuario_id"));
                p.setModuloId(rs.getInt("modulo_id"));
                
                // Pegando o nomeUsuario e o titulo do modulo do ResultSet
                p.setNomeUsuario(rs.getString("nome_usuario"));
                p.setNomeModulo(rs.getString("nome_modulo"));
                
                p.setConcluido(rs.getBoolean("concluido"));
                p.setDataConclusao(rs.getTimestamp("data_conclusao"));

                listaProgresso.add(p);
            }

            tabelaProgresso.setItems(listaProgresso);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void abrirTelaCadastroProgresso() throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/br/edu/tds/econolearn/telaCadastroProgresso.fxml"));
        Parent root = loader.load();

        Stage stage = (Stage) tabelaProgresso.getScene().getWindow();
        stage.setScene(new Scene(root));
    }

    @FXML
    private void excluirProgresso() throws SQLException {
        UsuarioProgresso pSelecionado = tabelaProgresso.getSelectionModel().getSelectedItem();

        if (pSelecionado == null) {
            mostrarAlerta("Selecione um registro na tabela para excluir.");
            return;
        }

        String sql = "DELETE FROM progresso_usuarios WHERE id = ?";

        try (Connection conn = Conexao.conectar(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, pSelecionado.getId());
            stmt.executeUpdate();

            carregarProgressos();
            mostrarAlerta("Progresso excluído com sucesso!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void editarProgresso() throws SQLException {
        UsuarioProgresso pSelecionado = tabelaProgresso.getSelectionModel().getSelectedItem();

        if (pSelecionado == null) {
            mostrarAlerta("Selecione um registro na tabela para editar.");
            return;
        }

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/br/edu/tds/econolearn/telaCadastroProgresso.fxml"));
            Parent root = loader.load();

            Stage stage = (Stage) tabelaProgresso.getScene().getWindow();
            stage.setScene(new Scene(root));

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void mostrarAlerta(String msg) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Sistema");
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }
    
    @FXML
    private void voltarParaDashboard() throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/br/edu/tds/econolearn/dashboard.fxml"));
        Parent root = loader.load();

        Stage stage = (Stage) btnVoltar.getScene().getWindow();
        stage.setScene(new Scene(root));
    }
}