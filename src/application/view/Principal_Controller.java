package application.view;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

public class Principal_Controller {
    
	@FXML
    private AnchorPane Form_Principal;
    
    @FXML
    private void initialize() {abrirPaginaInicial();}
    	
    	/*MÉTODO PARA CARREGAR AS TELAS NO ANCHOR PANE Form_Principal*/
    	
    	private void carregaTelas(String fxmlFile, String tituloFuncionalidade) {
    		try {
    		Parent fxml = FXMLLoader.load(getClass().getResource(fxmlFile));
    		Form_Principal.getChildren().clear(); //LIMPA O FORM PARA RECEBER NOVA TELA
    		Form_Principal.getChildren().add(fxml); //ADICIONA NOVA TELA AO FORM
    		
    		/*AJUSTA O CONTEÚDO PARA OCUPAR/AJUSTAR TODO O FORMULARIO OU TELA*/
    		Form_Principal.setTopAnchor(fxml, 0.0);
    		Form_Principal.setBottomAnchor(fxml, 0.0);
    		Form_Principal.setLeftAnchor(fxml, 0.0);
    		Form_Principal.setRightAnchor(fxml, 0.0);
    		
    		Scene cena = Form_Principal.getScene();
    		
    		if(cena!=null) {
    			Stage stage = (Stage) cena.getWindow();
    			stage.setTitle(tituloFuncionalidade);
    		}
    		
    		} catch(Exception e) {
    			e.printStackTrace();
    		}
    	}
    		public void close() {System.exit(0);}
    		
    		public void loggout() {
    			//FECHA A TELA ATUAL
    			Stage stageAtual = (Stage) Form_Principal.getScene().getWindow();
    			stageAtual.close();
    			//CARREGA A TELA DE LOGIN NOVAMENTE
    			try {
    				Parent root = FXMLLoader.load(getClass().getResource("login.fxml"));
    				Stage stageLogin = new Stage();
    				stageLogin.setScene(new Scene(root));
    				stageLogin.centerOnScreen();
    				stageLogin.show();
    			} catch(Exception e) {
    				e.printStackTrace();
    			}
    		}
    		
    		public void abrirCadastro() {
    			carregaTelas("Formulario.fxml" , "Cadastro" );
    		}
    		
    		public void abrirPaginaInicial() {
    			carregaTelas("Plano_Fundo.fxml", "Sistema | Página Inicial");
    		}
            
    		public void abrirFuncionario() {
    			carregaTelas("Funcionario.fxml", "Sistema | Cadastro de Funcionários");
    		}

}