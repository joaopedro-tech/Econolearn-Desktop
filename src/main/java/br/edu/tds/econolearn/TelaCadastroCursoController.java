package br.edu.tds.econolearn;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.text.Text;
import javafx.stage.Stage;

/**
 * @author  Joao Pedro
 */
public class TelaCadastroCursoController implements Initializable {

    @FXML
    private TextField txtNomeCurso;
    @FXML
    private TextField txtDescricao;
    @FXML
    private TextField txtIconeUrl;
    @FXML
    private Text lblTelaEditarCurso;
    @FXML
    private Button btnCadastrar;

    private Curso cursoEdicao;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
    }

    @FXML
    private void voltar() throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/br/edu/tds/econolearn/telaGerenciamentoCursos.fxml"));
        Parent root = loader.load();
        Stage stage = (Stage) txtNomeCurso.getScene().getWindow();
        stage.setScene(new Scene(root));
    }

    @FXML
    private void cadastrarCurso() throws IOException {
        if (cursoEdicao == null) {
            inserirCurso();
        } else {
            atualizarCurso();
        }
    }

    private void inserirCurso() throws IOException {
        String nome = txtNomeCurso.getText();
        String descricao = txtDescricao.getText();
        String iconeUrl = txtIconeUrl.getText();

        if (validarCampos(nome, descricao, iconeUrl)) {
            CursoDAO dao = new CursoDAO();
            Curso c = new Curso(nome, descricao, iconeUrl);
            dao.cadastrar(c);
            mostrarAlerta("O curso '" + c.getNome() + "' foi cadastrado com sucesso");
            voltar();
        }
    }

    private void atualizarCurso() throws IOException {
        String nome = txtNomeCurso.getText();
        String descricao = txtDescricao.getText();
        String iconeUrl = txtIconeUrl.getText();

        if (validarCampos(nome, descricao, iconeUrl)) {
            CursoDAO dao = new CursoDAO();
            
            // Em vez de criar um 'new Curso()', atualizamos as informações do objeto existente
            cursoEdicao.setNome(nome);
            cursoEdicao.setDescricao(descricao);
            cursoEdicao.setIcone_url(iconeUrl);
            
            // Passamos o objeto que contém o ID original para o banco saber qual linha atualizar
            dao.atualizar(cursoEdicao);
            
            mostrarAlerta("O curso '" + cursoEdicao.getNome() + "' foi atualizado com sucesso");
            voltar();
        }
    }

    public void setCurso(Curso c) {
        this.cursoEdicao = c;
        txtNomeCurso.setText(c.getNome());
        txtDescricao.setText(c.getDescricao());
        txtIconeUrl.setText(c.getIcone_url());

        lblTelaEditarCurso.setText("Atualizar Curso");
        btnCadastrar.setText("Salvar");
    }

    private boolean validarCampos(String nome, String descricao, String iconeUrl) {
        boolean valido = true;
        resetarEstilos();

        if (nome.isEmpty()) {
            txtNomeCurso.setStyle("-fx-background-color: transparent; -fx-border-color: red; -fx-border-width: 0 0 3 0;");
            valido = false;
        }
        if (descricao.isEmpty()) {
            txtDescricao.setStyle("-fx-background-color: transparent; -fx-border-color: red; -fx-border-width: 0 0 3 0;");
            valido = false;
        }
        if (iconeUrl.isEmpty()) {
            txtIconeUrl.setStyle("-fx-background-color: transparent; -fx-border-color: red; -fx-border-width: 0 0 3 0;");
            valido = false;
        }
        return valido;
    }

    private void resetarEstilos() {
        String estiloPadrao = "-fx-background-color: transparent; -fx-border-color: #006400; -fx-border-width: 0 0 3 0;";
        txtNomeCurso.setStyle(estiloPadrao);
        txtDescricao.setStyle(estiloPadrao);
        txtIconeUrl.setStyle(estiloPadrao);
    }

    private void mostrarAlerta(String msg) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Sistema");
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }
}