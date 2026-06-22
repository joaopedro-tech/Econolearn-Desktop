package br.edu.tds.econolearn;

import java.io.IOException;
import java.net.URL;
import java.util.Optional;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class TelaGerenciamentoModulosController implements Initializable {

    @FXML private TableView<Modulo> tabelaModulos;
    @FXML private TableColumn<Modulo, Integer> colOrdem;
    @FXML private TableColumn<Modulo, String> colTitulo;
    @FXML private TableColumn<Modulo, String> colVideoUrl;
    @FXML private Text lblNomeCurso; // Um Label na interface para mostrar "Módulos de: Curso X"

    private Curso cursoAtual;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        colOrdem.setCellValueFactory(new PropertyValueFactory<>("ordem"));
        colTitulo.setCellValueFactory(new PropertyValueFactory<>("titulo"));
        colVideoUrl.setCellValueFactory(new PropertyValueFactory<>("videoUrl"));
    }

    // Método chamado pela tela anterior para injetar o contexto do curso
    public void setCurso(Curso curso) {
        this.cursoAtual = curso;
        lblNomeCurso.setText("Módulos do Curso: " + curso.getNome());
        carregarModulos();
    }

    private void carregarModulos() {
        tabelaModulos.getItems().clear();
        ModuloDAO dao = new ModuloDAO();
        tabelaModulos.getItems().addAll(dao.listarPorCurso(cursoAtual.getId()));
    }

    @FXML
    private void abrirFormularioCadastroModulo() throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/br/edu/tds/econolearn/telaCadastroModulo.fxml"));
        Parent root = loader.load();
        
        // Passa o curso atual para que o formulário saiba qual é o curso_id do novo módulo
        TelaCadastroModuloController controller = loader.getController();
        controller.setCursoContexto(cursoAtual);
        
        Stage stage = (Stage) tabelaModulos.getScene().getWindow();
        stage.setScene(new Scene(root));
    }

    @FXML
    private void editarModuloSelecionado() throws IOException {
        Modulo moduloSelecionado = tabelaModulos.getSelectionModel().getSelectedItem();
        
        if (moduloSelecionado != null) {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/br/edu/tds/econolearn/telaCadastroModulo.fxml"));
            Parent root = loader.load();
            
            TelaCadastroModuloController controller = loader.getController();
            controller.setModuloEdicao(moduloSelecionado, cursoAtual);
            
            Stage stage = (Stage) tabelaModulos.getScene().getWindow();
            stage.setScene(new Scene(root));
        } else {
            mostrarAlerta("Atenção", "Selecione um módulo para editar.");
        }
    }

    @FXML
    private void excluirModuloSelecionado() {
        Modulo moduloSelecionado = tabelaModulos.getSelectionModel().getSelectedItem();
        
        if (moduloSelecionado != null) {
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION, "Deseja excluir o módulo '" + moduloSelecionado.getTitulo() + "'?", ButtonType.YES, ButtonType.NO);
            Optional<ButtonType> result = alert.showAndWait();
            if (result.isPresent() && result.get() == ButtonType.YES) {
                ModuloDAO dao = new ModuloDAO();
                dao.excluir(moduloSelecionado.getId());
                carregarModulos();
            }
        }
    }

    @FXML
    private void voltarParaCursos() throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/br/edu/tds/econolearn/telaGerenciamentoCursos.fxml"));
        Parent root = loader.load();
        Stage stage = (Stage) tabelaModulos.getScene().getWindow();
        stage.setScene(new Scene(root));
    }

    private void mostrarAlerta(String titulo, String msg) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }
}