package br.edu.tds.econolearn;

import java.io.IOException;
import java.net.URL;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

/**
 * FXML Controller class
 *
 * @author Joao Pedro Moraes da Silva
 */
public class TelaCadastroProgressoController implements Initializable {

    @FXML
    private TextField txtUsuarioId;

    @FXML
    private TextField txtModuloId;

    @FXML
    private CheckBox chkConcluido;

    @FXML
    private Button btnSalvar;

    @FXML
    private Button btnCancelar;

    private UsuarioProgresso progressoAtual; // Guarda o progresso se for uma edição
    private UsuarioProgressoDAO dao;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        dao = new UsuarioProgressoDAO();
    }

    // Este método é chamado pela tela de gerenciamento quando clicamos em "Editar"
    public void setProgresso(UsuarioProgresso progresso) {
        this.progressoAtual = progresso;
        
        // Preenche os campos com os dados do progresso selecionado
        txtUsuarioId.setText(String.valueOf(progresso.getUsuarioId()));
        txtModuloId.setText(String.valueOf(progresso.getModuloId()));
        chkConcluido.setSelected(progresso.isConcluido());
    }

    @FXML
    private void salvar() {
        try {
            // Validações básicas e conversões
            int usuarioId = Integer.parseInt(txtUsuarioId.getText());
            int moduloId = Integer.parseInt(txtModuloId.getText());
            boolean concluido = chkConcluido.isSelected();
            
            // Se estiver concluído, pega a data/hora atual. Se não, deixa nulo.
            Timestamp dataConclusao = concluido ? Timestamp.valueOf(LocalDateTime.now()) : null;

            if (progressoAtual == null) {
                // É um NOVO cadastro
                UsuarioProgresso novoProgresso = new UsuarioProgresso(usuarioId, moduloId, concluido, dataConclusao);
                dao.cadastrar(novoProgresso);
                mostrarAlerta("Progresso cadastrado com sucesso!");
            } else {
                // É uma EDIÇÃO
                progressoAtual.setUsuarioId(usuarioId);
                progressoAtual.setModuloId(moduloId);
                progressoAtual.setConcluido(concluido);
                
                // Lógica de atualização da data:
                // Se foi marcado como concluído agora e não tinha data antes, insere a data atual
                if (concluido && progressoAtual.getDataConclusao() == null) {
                    progressoAtual.setDataConclusao(Timestamp.valueOf(LocalDateTime.now()));
                } else if (!concluido) {
                    // Se desmarcou "concluído", remove a data
                    progressoAtual.setDataConclusao(null);
                }
                
                dao.atualizar(progressoAtual);
                mostrarAlerta("Progresso atualizado com sucesso!");
            }

            // Volta para a tela de gerenciamento
            voltarParaGerenciamento();

        } catch (NumberFormatException e) {
            mostrarAlerta("Por favor, insira apenas números válidos para ID do Usuário e ID do Módulo.");
        } catch (Exception e) {
            mostrarAlerta("Erro ao salvar: " + e.getMessage());
        }
    }

    @FXML
    private void cancelar() throws IOException {
        voltarParaGerenciamento();
    }

    // Método auxiliar para voltar à tela de tabela
    private void voltarParaGerenciamento() throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/br/edu/tds/econolearn/telaGerenciamentoUsuarioProgresso.fxml"));
        Parent root = loader.load();
        
        Stage stage = (Stage) btnSalvar.getScene().getWindow();
        stage.setScene(new Scene(root));
    }

    // Método auxiliar para exibir mensagens ao usuário
    private void mostrarAlerta(String msg) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Sistema de Progresso");
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }
}