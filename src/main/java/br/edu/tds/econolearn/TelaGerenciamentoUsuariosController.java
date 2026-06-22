package br.edu.tds.econolearn;

import java.io.IOException;
import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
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

public class TelaGerenciamentoUsuariosController implements Initializable {

    @FXML
    private TableView<Usuario> tabelaUsuarios;

    @FXML
    private TableColumn<Usuario, String> colNomeCompleto;

    @FXML
    private TableColumn<Usuario, String> colUsuario;

    @FXML
    private TableColumn<Usuario, String> colEmail;

    @FXML
    private TableColumn<Usuario, String> colCPF;
    
    @FXML
    private Button btnVoltar;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        colNomeCompleto.setCellValueFactory(new PropertyValueFactory<>("nomeCompleto"));
        colUsuario.setCellValueFactory(new PropertyValueFactory<>("nomeUsuario"));
        colEmail.setCellValueFactory(new PropertyValueFactory<>("email"));
        colCPF.setCellValueFactory(new PropertyValueFactory<>("cpf"));

        carregarUsuarios();
    }

    // ==========================================
    // NOVO MÉTODO: Ver Progresso do Usuário
    // ==========================================
    @FXML
    private void verProgressoUsuario() {
        Usuario uSelecionado = tabelaUsuarios.getSelectionModel().getSelectedItem();

        if (uSelecionado == null) {
            mostrarAlerta("Selecione um usuário na tabela para ver o progresso.");
            return;
        }

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/br/edu/tds/econolearn/telaGerenciamentoUsuarioProgresso.fxml"));
            Parent root = loader.load();

            // Pega o controlador da tela de progresso e passa o ID do usuário selecionado
            TelaGerenciamentoUsuarioProgressoController controller = loader.getController();
            controller.setUsuarioFiltro(uSelecionado.getId());

            Stage stage = (Stage) tabelaUsuarios.getScene().getWindow();
            stage.setScene(new Scene(root));
        } catch (IOException e) {
            e.printStackTrace();
            mostrarAlerta("Erro ao abrir a tela de progresso.");
        }
    }

    @FXML
    private void abrirTelaCadastroUsuario() throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/br/edu/tds/econolearn/telaCadastroUsuario.fxml"));
        Parent root = loader.load();
        Stage stage = (Stage) tabelaUsuarios.getScene().getWindow();
        stage.setScene(new Scene(root));
    }

   private void carregarUsuarios() {
        ObservableList<Usuario> listaUsuarios = FXCollections.observableArrayList();
        String sql = "SELECT * FROM usuarios";
        try (Connection conn = Conexao.conectar()) {
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Usuario u = new Usuario();
                u.setId(rs.getInt("id")); 
                u.setNomeCompleto(rs.getString("nomeCompleto"));
                u.setNomeUsuario(rs.getString("nomeUsuario"));
                u.setEmail(rs.getString("email"));
                u.setCpf(rs.getString("cpf"));
                u.setSenha(rs.getString("senha"));
                u.setRole(rs.getString("role"));

                listaUsuarios.add(u);
            }
            tabelaUsuarios.setItems(listaUsuarios);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

   @FXML
    private void excluirUsuario() throws SQLException {
        Usuario uSelecionado = tabelaUsuarios.getSelectionModel().getSelectedItem();

        if (uSelecionado == null) {
            mostrarAlerta("Selecione um usuário na tabela para excluir.");
            return;
        }

        String sql = "DELETE FROM usuarios WHERE id = ?";
        try (Connection conn = Conexao.conectar(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, uSelecionado.getId());
            stmt.executeUpdate();

            carregarUsuarios();
            mostrarAlerta("Usuário excluído com sucesso!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void editarUsuario() throws SQLException {
        Usuario uSelecionado = tabelaUsuarios.getSelectionModel().getSelectedItem();

        if (uSelecionado == null) {
            mostrarAlerta("Selecione um usuário na tabela para editar.");
            return;
        }

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/br/edu/tds/econolearn/telaCadastroUsuario.fxml"));
            Parent root = loader.load();

            TelaCadastroUsuarioController controller = loader.getController();
            controller.setUsuario(uSelecionado);

            Stage stage = (Stage) tabelaUsuarios.getScene().getWindow();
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