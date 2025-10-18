package application.view;

import javafx.scene.control.TextField;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.stage.Stage;

public class login_Controller {
/* ENCAPSULAMENTO DOS COMPONENTES DO FORMULÁRIO*/
/* INICIO ENCAPSULAMENTO*/
	 @FXML
	    private Button btn_Entrar;

	    @FXML
	    private Button btn_Fechar;

	    @FXML
	    private TextField txt_Senha;

	    @FXML
	    private TextField txt_Usuario;
/* FINAL ENCAPSULAMENTO*/
	    
/* MÉTODO PARA FECHAR O SISTEMA*/
	    public void close() {System.exit(0);
	    
	    }
/*MÉTODO DE ENTRAR OU LOGIN*/
	    public void login() {
	    	String usuario = txt_Usuario.getText();
	    	String senha = txt_Senha.getText();
	    	
	    	Alert mensagem;
	    	if(usuario.equals("admin") && senha.equals("123")) {
	    		mensagem = new Alert(Alert.AlertType.CONFIRMATION); //CRIA UMA NOVA MENSAGEM
	    		mensagem.setTitle("Confirmação"); //INFORMA O TITULO DA MENSAGEM
	    		mensagem.setHeaderText(null); //REMOVE O CABEÇALHO DA MENSAGEM
	    		mensagem.setContentText("Bem - Vindo ao Sistema! " + usuario); //TEXTO DO CORPO DA MENSAGEM
	    		mensagem.showAndWait(); //MOSTRA A MENSAGEM
	    		
	    		/*FECHAR TELA DE LOGIN*/
	    		btn_Entrar.getScene().getWindow().hide();
	    		try {
	    		Parent root = FXMLLoader.load(getClass().getResource("principal.fxml"));
	    		Stage stage = new Stage();
	    		Scene scene = new Scene(root);
	    		
	    		/*CONFIGURA PROPRIEDADES DA TELA OU FORMULÁRIO*/
	    		stage.setScene(scene);
	    		stage.setTitle("Sistema by Pedro Lucas"); //TITULO DO FORMULÁRIO
	    		stage.centerOnScreen(); //ENTRALIZAR FORMULÁRIO
	    		stage.setMaximized(true); //INICIALIZA FORMULAÁIO MAXIMIZADO
	    		stage.show(); //MOSTRA O FORMULÁRIO
	    		}catch(Exception e) {
	    			e.printStackTrace();
	    		}
	    		
	    	}else {
	    		mensagem = new Alert(Alert.AlertType.ERROR); //CRIA UMA NOVA MENSAGEM
	    		mensagem.setTitle("ERRO"); //INFORMA O TITULO DA MENSAGEM
	    		mensagem.setHeaderText(null); //REMOVE O CABEÇALHO DA MENSAGEM
	    		mensagem.setContentText("Usuário ou Senha incorretos! "); //TEXTO DO CORPO DA MENSAGEM
	    		mensagem.showAndWait(); //MOSTRA A MENSAGEM
	    	}
	    }
	    
/*@Override e @FXML INDICA QUE SERÁ CARREGADO
 * JUNTO COM A PÁGINA OU FORMULÁRIO
 */
	    
//MÉTODOS QUE SERÃO CARREGADOS JUNTO COM O FORMULÁRIO
	    
@FXML
private void initialize() {
	/*VINCULA A AÇÃO DO BOTÃO FECHAR AO MÉTODO CLOSE*/
	btn_Fechar.setOnAction(e->{close();});
	
	/*VINCULA A AÇÃO DO BOTÃO ENTRARAO MÉTODO LOGIN*/
	btn_Entrar.setOnAction(e->{login();});
	
	/*ACIONAR O ENTER NO TEXT FIELD USUARIO E ACESSAR O PASSWORD FILD DE SENHA */
	txt_Usuario.setOnAction(e->{txt_Senha.requestFocus();});
    
	/*ACIONAR O ENTER NO PASSWORD FIELD DE SENHA E ACESSAR O MÉTODO DE LOGIN*/
	txt_Senha.setOnAction(e->{login();});
}
}
