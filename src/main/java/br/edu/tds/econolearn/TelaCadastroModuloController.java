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
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.text.Text;
import javafx.stage.Stage;

/**
 * @author Joao Pedro 
 */
public class TelaCadastroModuloController implements Initializable {

    @FXML private TextField txtOrdem;
    @FXML private TextField txtTituloModulo;
    @FXML private TextArea txtDescricaoModulo;
    @FXML private TextField txtVideoUrl;
    @FXML private Text lblTelaEditarModulo;
    @FXML private Button btnSalvar;

    private Curso cursoContexto;
    private Modulo moduloEdicao;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
    }

    // Configura o contexto quando for um NOVO módulo
    public void setCursoContexto(Curso curso) {
        this.cursoContexto = curso;
        lblTelaEditarModulo.setText("Cadastrar Módulo");
        btnSalvar.setText("Cadastrar");
    }

    // Configura o contexto quando for EDITAR um módulo existente
    public void setModuloEdicao(Modulo modulo, Curso curso) {
        this.moduloEdicao = modulo;
        this.cursoContexto = curso;

        txtOrdem.setText(String.valueOf(modulo.getOrdem()));
        txtTituloModulo.setText(modulo.getTitulo());
        txtDescricaoModulo.setText(modulo.getDescricao());
        txtVideoUrl.setText(modulo.getVideoUrl());

        lblTelaEditarModulo.setText("Atualizar Módulo");
        btnSalvar.setText("Salvar");
    }

    @FXML
    private void salvarModulo() throws IOException {
        String ordemStr = txtOrdem.getText();
        String titulo = txtTituloModulo.getText();
        String descricao = txtDescricaoModulo.getText();
        String videoUrl = txtVideoUrl.getText();

        if (validarCampos(ordemStr, titulo, descricao, videoUrl)) {
            int ordem = Integer.parseInt(ordemStr);
            ModuloDAO dao = new ModuloDAO();

            // Pega o ID atual se for edição, ou -1 se for um novo módulo
            int moduloIdAtual = (moduloEdicao != null) ? moduloEdicao.getId() : -1;

            // VERIFICAÇÃO: Checa se a ordem já existe para este curso no banco de dados
            if (dao.ordemJaExiste(cursoContexto.getId(), ordem, moduloIdAtual)) {
                mostrarAlertaErro("Já existe um módulo na ordem " + ordem + " para este curso. Escolha outra ordem.");
                txtOrdem.setStyle("-fx-background-color: transparent; -fx-border-color: red; -fx-border-width: 0 0 3 0;");
                return; // Interrompe o salvamento
            }

            if (moduloEdicao == null) {
                // Inserção (Novo Módulo)
                Modulo novoModulo = new Modulo(cursoContexto.getId(), ordem, titulo, descricao, videoUrl);
                dao.cadastrar(novoModulo);
                mostrarAlerta("Módulo '" + titulo + "' cadastrado com sucesso!");
            } else {
                // Atualização (Mantém o ID original do banco)
                moduloEdicao.setOrdem(ordem);
                moduloEdicao.setTitulo(titulo);
                moduloEdicao.setDescricao(descricao);
                moduloEdicao.setVideoUrl(videoUrl);
                
                dao.atualizar(moduloEdicao);
                mostrarAlerta("Módulo '" + titulo + "' atualizado com sucesso!");
            }
            voltar();
        }
    }

    @FXML
    private void voltar() throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/br/edu/tds/econolearn/telaGerenciamentoModulos.fxml"));
        Parent root = loader.load();
        
        // Devolve o controle para a tela de listagem de módulos com o curso correto
        TelaGerenciamentoModulosController controller = loader.getController();
        controller.setCurso(cursoContexto);
        
        Stage stage = (Stage) txtTituloModulo.getScene().getWindow();
        stage.setScene(new Scene(root));
    }

    private boolean validarCampos(String ordem, String titulo, String descricao, String videoUrl) {
        boolean valido = true;
        resetarEstilos();

        // Valida se a ordem é um número válido
        try {
            Integer.parseInt(ordem);
        } catch (NumberFormatException e) {
            txtOrdem.setStyle("-fx-background-color: transparent; -fx-border-color: red; -fx-border-width: 0 0 3 0;");
            valido = false;
        }

        if (titulo.isEmpty()) {
            txtTituloModulo.setStyle("-fx-background-color: transparent; -fx-border-color: red; -fx-border-width: 0 0 3 0;");
            valido = false;
        }
        if (descricao.isEmpty()) {
            txtDescricaoModulo.setStyle("-fx-border-color: red; -fx-border-width: 1 1 1 1;");
            valido = false;
        }
        if (videoUrl.isEmpty()) {
            txtVideoUrl.setStyle("-fx-background-color: transparent; -fx-border-color: red; -fx-border-width: 0 0 3 0;");
            valido = false;
        }
        return valido;
    }

    private void resetarEstilos() {
        String estiloLinha = "-fx-background-color: transparent; -fx-border-color: #006400; -fx-border-width: 0 0 3 0;";
        txtOrdem.setStyle(estiloLinha);
        txtTituloModulo.setStyle(estiloLinha);
        txtVideoUrl.setStyle(estiloLinha);
        txtDescricaoModulo.setStyle("-fx-border-color: #006400;");
    }

    private void mostrarAlerta(String msg) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Sistema");
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }

    // Novo método para exibir erros
    private void mostrarAlertaErro(String msg) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Erro de Validação");
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }
}