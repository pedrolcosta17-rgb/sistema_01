package application.view;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

public class Formulario_Controller {
	@FXML
    private TableColumn<?, ?> Col_Descricao;

    @FXML
    private TableColumn<?, ?> Col_id;

    @FXML
    private AnchorPane Form_Cadastro;

    @FXML
    private Button btn_cancelar;

    @FXML
    private Button btn_editar;

    @FXML
    private Button btn_excluir;

    @FXML
    private Button btn_novo;

    @FXML
    private Button btn_sair;

    @FXML
    private Button btn_salvar;

    @FXML
    private TableView<?> tab_Dados;

    @FXML
    private TextField txt_Buscar;
    
    public int statusForm;
    
    @FXML
    protected void Sair() {
    	try {
    		/*PEGA A CENA DA JANELA ATUAL*/
    		Stage stage = (Stage) btn_sair.getScene().getWindow();
    		/*LOCALIZA O FORM*/
    		AnchorPane form = (AnchorPane) stage.getScene().lookup("#Form_Principal");
    		
    		/*CARREGA INICIO SISTEMA*/
    		Parent fxml = FXMLLoader.load(getClass().getResource("Plano_Fundo.fxml"));
    		form.getChildren().setAll(fxml);
    		
    		form.setTopAnchor(fxml, 0.0);
    		form.setBottomAnchor(fxml, 0.0);
    		form.setLeftAnchor(fxml, 0.0);
    		form.setRightAnchor(fxml, 0.0);
    		
    		stage.setTitle("Sistema | Página Inicial");
    		
    	}catch(Exception e) {
    		e.printStackTrace();
    	}
    }
    
    @FXML
    protected void init() {//MÉTODO INITIALIZE();
    	carregarDados(null);
    	
    	txt_Buscar.setOnAction(e->{carregarDados(txt_Buscar.getText());});
    	
    	btn_novo.setOnAction(e->{
    		statusForm = 1;
    		emEdicao(true);
    		habilitaCampos(true);
    		limparCampos();
    	});
    	
    	btn_editar.setOnAction(e->{
    		statusForm = 2;
    		emEdicao(true);
    		habilitaCampos(true);
    	});
    	
    	btn_sair.setOnAction(e->{Sair();});
    	
        btn_salvar.setOnAction(e->{Salvar();});
		
		btn_cancelar.setOnAction(e->{carregarDados(null);});
		
		btn_excluir.setOnAction(e->{Excluir();});
    	
    	Form_Cadastro.sceneProperty().addListener((obs, oldScene, newScene)->{
	    	if (newScene != null) {
	    		newScene.setOnKeyPressed(e->{
	    			KeyCode key = e.getCode();
	    			
	    			switch(key) {
	    			case ESCAPE:
	    				Sair();
	    				break;
	    			default:
	    				break;
	    			}
	    		});
	    	  }
	      });
    }
    
    protected void habilitaCampos(boolean status) {
    	for(javafx.scene.Node node: Form_Cadastro.getChildren()) {
    		if(node instanceof TextField) {
    			((TextField) node).setDisable(!status);
    		}
    	}
    }
    
    protected void limparCampos() {
    	for(javafx.scene.Node node: Form_Cadastro.getChildren()) {
    		if(node instanceof TextField) {
    			((TextField) node).clear();;
    		}
    	}
    }
    
    protected void emEdicao(boolean status) {
    	if(!status) {
    		statusForm = 0;
    	}
    	
    	btn_novo.setDisable(status);
    	btn_editar.setDisable(status);
    	btn_excluir.setDisable(status);
    	btn_cancelar.setDisable(!status);
    	btn_salvar.setDisable(!status);
    }
    
    protected void carregarDados(String id) {
    	
    }
    
    protected void Salvar() {
    	
    }
    
    protected void Excluir() {
    	
    }
    
}
