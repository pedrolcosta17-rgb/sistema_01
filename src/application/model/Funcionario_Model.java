package application.model;

import java.util.Date;

public class Funcionario_Model {

	private int id;
	private String nome;
	private String cpf;
	private String rg;
	private String cargo;
	private String salario;
	private String usuario;
	private String senha;
	private Date data_cadastro;
	private Date data_alteracao;
	
	public Funcionario_Model(
			int id,
			String nome,
			String cpf,
			String rg,
			String cargo,
			String salario,
			String usuario,
			String senha,
			Date data_cadastro,
			Date data_alteracao
			) {
		this.id = id;
		this.nome = nome;
		this.cpf = cpf;
		this.rg = rg;
		this.cargo = cargo;
		this.salario = salario;
		this.usuario = usuario;
		this.senha = senha;
		this.data_cadastro = data_cadastro;
		this.data_alteracao = data_alteracao;
	}
	
	//GETTERS E SETTERS
	
	public int getID() {return id;}
	public void setID(int id) {this.id = id;}
	
	public String getNOME() {return nome;}
	public void setNOME(String nome) {this.nome = nome;}
	
	public String getCPF() {return cpf;}
	public void setCPF(String cpf) {this.cpf = cpf;}
	
	public String getRG() {return rg;}
	public void setRG(String rg) {this.rg = rg;}
	
	public String getCARGO() {return cargo;}
	public void setCARGO(String cargo) {this.cargo = cargo;}
	
	public String getSALARIO() {return salario;}
	public void setSALARIO(String salario) {this.salario = salario;}
	
	public String getUSUARIO() {return usuario;}
	public void setUSUARIO(String usuario) {this.usuario = usuario;}
	
	
	public String getSENHA() {return senha;}
	public void setSENHA(String senha) {this.senha = senha;}
	
	public Date getDATA_CADASTRO() {return data_cadastro;}
	public void setDATA_CADASTRO(Date data_cadastro) {this.data_cadastro = data_cadastro;}
	
	public Date getDATA_ALTERACAO() {return data_alteracao;}
	public void setDATA_ALTERACAO(Date data_alteracao) {this.data_alteracao = data_alteracao;}
}
