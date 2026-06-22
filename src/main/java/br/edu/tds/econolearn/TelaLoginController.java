package br.edu.tds.econolearn;

import java.io.IOException;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class TelaLoginController {

    @FXML
    private TextField txtUsuario;
    @FXML
    private PasswordField txtSenha;
    @FXML
    private Label lblUsuario;
    @FXML
    private Label lblSenha;
    

    @FXML
    private void abrirTelaCadastroUsuario() throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/br/edu/tds/econolearn/telaCadastroUsuario.fxml"));

        Parent root = loader.load();

        // Trocando de tela 
        Stage stage = (Stage) txtUsuario.getScene().getWindow();
        stage.setScene(new Scene(root));
    }

    @FXML
    private void realizarLogin() throws IOException {

        String usuario = txtUsuario.getText();
        String senha = txtSenha.getText();

        if (usuario.isEmpty() && senha.isEmpty()) {
            lblUsuario.setText("* Campo usuário é obrigatório");
            lblSenha.setText("* Campo senha é obrigatório");
            System.out.println("Campo usuário e campo senha são obrigatórios");
            return;
        }

        if (usuario.isEmpty()) {
            lblUsuario.setText("* Campo usuário é obrigatório");
            lblSenha.setText("");
            System.out.println("Campo usuário é obrigatório");
            return;
        }
        if (senha.isEmpty()) {
            lblUsuario.setText("");
            lblSenha.setText("* Campo senha é obrigatório");
            System.out.println("Campo senha é obrigatório");
            return;
        }

        lblUsuario.setText("");
        lblSenha.setText("");

        UsuarioDAO dao = new UsuarioDAO();
        // Verifica se o email e a senha existem e batem no banco
        Boolean loginValido = dao.login(usuario, senha);

        if (loginValido) {
            // Se as credenciais estão corretas, vamos verificar a role
            String role = dao.buscarRole(usuario);

            if ("admin".equalsIgnoreCase(role)) {
                // Login com sucesso para Administrador
                System.out.println("Login feito (Admin)");
                
                // Alterado para carregar o dashboard.fxml
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/br/edu/tds/econolearn/dashboard.fxml"));

                Parent root = loader.load();

                // Trocando de tela
                Stage stage = (Stage) txtUsuario.getScene().getWindow();
                stage.setScene(new Scene(root));
            } else {
                // A senha está certa, mas não é admin
                lblUsuario.setText("você não tem permissão de logar");
                lblSenha.setText("");
                System.out.println("Tentativa de login bloqueada: Usuário não é admin.");
            }

        } else {
            // Falha no login (usuário ou senha incorretos)
            lblUsuario.setText("Usuário/Senha incorreto(a)");
            lblSenha.setText("Usuário/Senha incorreto(a)");
            System.out.println("Falha no login");
        }

        System.out.println("Usuário: " + usuario);
        System.out.println("Senha  : " + senha);
    }
}