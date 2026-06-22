package br.edu.tds.econolearn;

import java.io.IOException;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

public class DashboardController {

    @FXML
    private BorderPane painelPrincipal;

    @FXML
    private void abrirUsuarios() throws IOException {
        System.out.println("Abrir Usuários");
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/br/edu/tds/econolearn/telaGerenciamentoUsuarios.fxml"));
        Parent root = loader.load();
        Stage stage = (Stage) painelPrincipal.getScene().getWindow();
        stage.setScene(new Scene(root));
    }

    @FXML
    private void abrirCursos() throws IOException {
        System.out.println("Abrir Cursos");
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/br/edu/tds/econolearn/telaGerenciamentoCursos.fxml"));
        Parent root = loader.load();
        
        // Mantém a navegação na mesma janela
        Stage stage = (Stage) painelPrincipal.getScene().getWindow();
        stage.setScene(new Scene(root));
    }

    @FXML
    private void logout() throws IOException {
        System.out.println("logout");
        Stage stage = (Stage) painelPrincipal.getScene().getWindow();
        stage.close();
    }
}