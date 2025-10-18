package application.view;

import java.util.Date;
import java.util.List;

import application.dao.Funcionario_DAO;
import application.model.Funcionario_Model;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;

public class Funcionario_Controller extends Formulario_Controller {

	@FXML
	private TextField txt_Buscar;
	@FXML
	private TextField Cpf;
	@FXML
	private TextField Cargo;
	@FXML
	private TextField Data_Cadastro;
	@FXML
	private TextField Nome;
	@FXML
	private TextField Rg;
	@FXML
	private TextField Salario;
	@FXML
	private TextField Senha;
	@FXML
	private TextField Usuario;
	@FXML
	private TextField Data_Alteracao;
	@FXML
	private TableColumn<Funcionario_Model, String> Col_Descricao;
	@FXML
	private TableColumn<Funcionario_Model, Integer> Col_id;
	@FXML
	private TableView<Funcionario_Model> tab_Dados;

	private ObservableList<Funcionario_Model> funcionarioList;

	@FXML
	public void initialize() {
		super.init();

		Col_id.setCellValueFactory(
				data -> new javafx.beans.property.SimpleIntegerProperty(data.getValue().getID()).asObject());

		Col_Descricao
				.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getNOME()));

		carregarDados(null);

		// IDENTIFICA A SELEÇÃO NA TABLE VIEW E ATUALIZA OS DADOS NOS CAMPOS DO
		// FORMULARIO
		tab_Dados.getSelectionModel().selectedItemProperty().addListener((obs, selecao, novaSelecao) -> {
			if (novaSelecao != null) {
				Nome.setText(novaSelecao.getNOME());
				Cpf.setText(novaSelecao.getCPF());
				Rg.setText(novaSelecao.getRG());
				Cargo.setText(novaSelecao.getCARGO());
				Salario.setText(novaSelecao.getSALARIO());
				Usuario.setText(novaSelecao.getUSUARIO());
				Senha.setText(novaSelecao.getSENHA());
				Data_Cadastro.setText(novaSelecao.getDATA_CADASTRO().toString());

			}
		});
		// tabDados.setFocusTraversable(true);
		// tabDados.requestFocus();
		Platform.runLater(() -> tab_Dados.requestFocus());
	}

	protected void carregarDados(String desc) {
		emEdicao(false);
		habilitaCampos(false);

		Funcionario_DAO dao = new Funcionario_DAO();
		List<Funcionario_Model> funcionarios = dao.listarFuncionarios(desc);
		funcionarioList = FXCollections.observableArrayList(funcionarios);
		tab_Dados.setItems(funcionarioList);

		if (!funcionarioList.isEmpty()) {
			tab_Dados.getSelectionModel().selectFirst();
			tab_Dados.getFocusModel();

			Funcionario_Model funcionario = tab_Dados.getSelectionModel().getSelectedItem();
			if (funcionario != null) {
				Nome.setText(funcionario.getNOME());
				Cpf.setText(funcionario.getCPF());
				Rg.setText(funcionario.getRG());
				Cargo.setText(funcionario.getCARGO());
				Salario.setText(funcionario.getSALARIO());
				Usuario.setText(funcionario.getUSUARIO());
				Senha.setText(funcionario.getSENHA());
				Data_Cadastro.setText(funcionario.getDATA_CADASTRO().toString());
			}
		}
	}

	@FXML
	protected void Salvar() {
		Funcionario_DAO dao = new Funcionario_DAO();
		try {	
			String nome = Nome.getText();
			String cpf = Cpf.getText();
			String rg = Rg.getText();
			String cargo=Cargo.getText();
			String salario = Salario.getText();
			String usuario = Usuario.getText();
			String senha = Senha.getText();
			Date data=new Date();
			
			if(statusForm==1) {
				Funcionario_Model novoFuncionario=
						new Funcionario_Model(0,nome,cpf,rg,cargo,
								salario,usuario,senha,data,data);
			boolean ok = dao.inserirFuncionario(novoFuncionario);
			
			if (ok) {
				//MENAGEM DE CADASTRO CONCLUIDO
			} else {
				//MENSAGEM DE ERRO AO CADASTRAR
			}
				
				
		} else if(statusForm==2) {
				int id = tab_Dados.getSelectionModel().getSelectedItem().getID();
				Funcionario_Model atualizaFuncionario = new Funcionario_Model(id,nome,cpf,
						rg,cargo,salario,usuario,senha,null,null);
				boolean ok = dao.atualizarFuncionario(atualizaFuncionario);
						if (ok) {
							//MENSAGEM DE ALTERAÇÃO BEM SUCEDIDO
						} else {
							//MENSAGEM DE ERRO AO ATUALIZAR
						}
			} else {return;}
		}catch (Exception e) {
			e.printStackTrace();
			
		} finally {
			carregarDados(null);
		}
		}
	
	@FXML protected void Excluir() {
		Funcionario_DAO dao = new Funcionario_DAO();
		try {
		int id = tab_Dados.getSelectionModel().getSelectedItem().getID();
		boolean ok = dao.excluirFuncionario(id);
		
		if(ok) {
			//MENSAGEM DE EXCLUIDO COM SUCESSO
			
		} else {
			//MENSAGEM DE ERRO AO EXCLUIR
		}
		}finally {
			carregarDados(null);
		}
	}
	}

