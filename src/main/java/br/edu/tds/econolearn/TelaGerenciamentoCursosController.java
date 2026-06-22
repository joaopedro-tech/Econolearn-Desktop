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
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

/**
 * @author Joao Pedro
 */
public class TelaGerenciamentoCursosController implements Initializable {

    @FXML
    private TableView<Curso> tabelaCursos;
    @FXML
    private TableColumn<Curso, String> colNome;
    @FXML
    private TableColumn<Curso, String> colDescricao;
    @FXML
    private TableColumn<Curso, String> colIconeUrl;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // Vincula as colunas do TableView com os atributos da classe Curso
        colNome.setCellValueFactory(new PropertyValueFactory<>("nome"));
        colDescricao.setCellValueFactory(new PropertyValueFactory<>("descricao"));
        colIconeUrl.setCellValueFactory(new PropertyValueFactory<>("icone_url"));
        
        // Carrega os dados vindos do Banco de Dados direto na tabela
        carregarCursos();
    }

    private void carregarCursos() {
        tabelaCursos.getItems().clear(); // Limpa dados antigos da tabela
        CursoDAO dao = new CursoDAO();
        tabelaCursos.getItems().addAll(dao.listarCursos()); // Adiciona a lista atualizada
    }

    @FXML
    private void abrirFormularioCadastro() throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/br/edu/tds/econolearn/telaCadastroCurso.fxml"));
        Parent root = loader.load();
        Stage stage = (Stage) tabelaCursos.getScene().getWindow();
        stage.setScene(new Scene(root));
    }

    @FXML
    private void editarCursoSelecionado() throws IOException {
        Curso cursoSelecionado = tabelaCursos.getSelectionModel().getSelectedItem();
        
        if (cursoSelecionado != null) {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/br/edu/tds/econolearn/telaCadastroCurso.fxml"));
            Parent root = loader.load();
            
            // Envia o curso selecionado para a tela de edição
            TelaCadastroCursoController controller = loader.getController();
            controller.setCurso(cursoSelecionado);
            
            Stage stage = (Stage) tabelaCursos.getScene().getWindow();
            stage.setScene(new Scene(root));
        } else {
            mostrarAlerta("Atenção", "Selecione um curso na tabela para editar.", Alert.AlertType.WARNING);
        }
    }

    @FXML
    private void excluirCursoSelecionado() {
        Curso cursoSelecionado = tabelaCursos.getSelectionModel().getSelectedItem();
        
        if (cursoSelecionado != null) {
            // Cria um alerta de confirmação de segurança antes de apagar
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Confirmar Exclusão");
            alert.setHeaderText(null);
            alert.setContentText("Tem certeza que deseja excluir o curso '" + cursoSelecionado.getNome() + "'?");
            
            Optional<ButtonType> result = alert.showAndWait();
            if (result.isPresent() && result.get() == ButtonType.OK) {
                CursoDAO dao = new CursoDAO();
                dao.excluir(cursoSelecionado.getId());
                
                // Recarrega os dados na tabela para sumir com o excluído
                carregarCursos();
                mostrarAlerta("Sucesso", "Curso excluído com sucesso!", Alert.AlertType.INFORMATION);
            }
        } else {
            mostrarAlerta("Atenção", "Selecione um curso na tabela para poder excluir.", Alert.AlertType.WARNING);
        }
    }

    private void mostrarAlerta(String titulo, String msg, Alert.AlertType tipo) {
        Alert alert = new Alert(tipo);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }
    
    @FXML
    private void gerenciarModulosDoCurso() throws IOException {
        Curso cursoSelecionado = tabelaCursos.getSelectionModel().getSelectedItem();

        if (cursoSelecionado != null) {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/br/edu/tds/econolearn/telaGerenciamentoModulos.fxml"));
            Parent root = loader.load();

            // Passa o curso selecionado para o controlador da tela de módulos
            TelaGerenciamentoModulosController controller = loader.getController();
            controller.setCurso(cursoSelecionado);

            Stage stage = (Stage) tabelaCursos.getScene().getWindow();
            stage.setScene(new Scene(root));
        } else {
            mostrarAlerta("Atenção", "Selecione um curso na tabela para gerenciar os módulos.", Alert.AlertType.WARNING);
        }
    }
    
    @FXML
    private void voltarParaDashboard() throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/br/edu/tds/econolearn/dashboard.fxml"));
        Parent root = loader.load();
        
        // Obtém o Stage atual a partir da tabela
        Stage stage = (Stage) tabelaCursos.getScene().getWindow();
        stage.setScene(new Scene(root));
    }
    
}