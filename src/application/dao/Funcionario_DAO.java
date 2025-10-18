package application.dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import application.model.Funcionario_Model;
import application.util.Conexao;

public class Funcionario_DAO {


		//LISTAR
		
		public List<Funcionario_Model> listarFuncionarios(String desc){
			Connection conn = null;
			PreparedStatement query = null;
			ResultSet resultado = null;
			
			List <Funcionario_Model> funcionarios = new ArrayList <Funcionario_Model>();
			try {
				conn = Conexao.getConnection();
				if(conn == null) return funcionarios;
				String sql = "select * from funcionarios";
				
				if(desc != null && !desc.isEmpty()) {
					sql = "select *from funcionarios where nome like ?";
					query = conn.prepareStatement(sql);
					query.setString(1, "%"+desc+"%");
				} else {
					query = conn.prepareStatement(sql);
				}
				
				resultado = query.executeQuery();
				
				while(resultado.next()) {
					Funcionario_Model f = new Funcionario_Model(
							resultado.getInt("id"),
							resultado.getString("nome"),
							resultado.getString("cpf"),
							resultado.getString("rg"),
							resultado.getString("cargo"),
							resultado.getString("salario"),
							resultado.getString("usuario"),
							resultado.getString("senha"),
							resultado.getDate("data_cadastro"),
							resultado.getDate("data_alteracao")				
							);
					f.setID(resultado.getInt("id"));
					f.setNOME(resultado.getString("nome"));
					f.setCPF(resultado.getString("cpf"));
					f.setRG(resultado.getString("rg"));
					f.setCARGO(resultado.getString("cargo"));
					f.setSALARIO(resultado.getString("salario"));
					f.setUSUARIO(resultado.getString("usuario"));
					f.setSENHA(resultado.getString("senha"));
					f.setDATA_CADASTRO(resultado.getDate("data_cadastro"));
					f.setDATA_ALTERACAO(resultado.getDate("data_alteracao"));
					funcionarios.add(f);
				}
				
			} catch(Exception e) {
				e.printStackTrace();
			}
			return funcionarios;
		}
		
		//INSERT
		public boolean inserirFuncionario(Funcionario_Model f) {
			Connection conn=null;
			PreparedStatement query = null;
			try {
			conn = Conexao.getConnection();
			String sql="insert funcionarios"+
			"(nome,cpf,rg,cargo,salario,usuario,senha,data_cadastro,data_alteracao)"+
			" values (?,?,?,?,?,?,?,now(),null)";
			
			query = conn.prepareStatement(sql);
			query.setString(1, f.getNOME());
			query.setString(2, f.getCPF());
			query.setString(3, f.getRG());
			query.setString(4, f.getCARGO());
			query.setString(5, f.getSALARIO());
			query.setString(6, f.getUSUARIO());
			query.setString(7, f.getSENHA());
			
			int insert = query.executeUpdate();
			
			return insert>0;
			
			}catch(Exception e ) {
				e.printStackTrace();
			return false;
			}			
			
		}
		
		//UPDATE
		public boolean atualizarFuncionario(Funcionario_Model f) {
			Connection conn=null;
			PreparedStatement query = null;
			try {
			conn = Conexao.getConnection();
			String sql="update funcionarios set nome = ?, cpf = ?, rg = ?, cargo = ?,"+
			"salario = ?, usuario = ?, senha = ?, data_alteracao = now() where id =?";
			
			query=conn.prepareStatement(sql);
			query.setString(1, f.getNOME());
			query.setString(2, f.getCPF());
			query.setString(3, f.getRG());
			query.setString(4, f.getCARGO());
			query.setString(5, f.getSALARIO());
			query.setString(6, f.getUSUARIO());
			query.setString(7, f.getSENHA());
			query.setInt(8, f.getID());
			
			int update = query.executeUpdate();
			
			return update>0;
			
			}catch(Exception e ) {
				e.printStackTrace();
			return false;
			}		
		}
		
		//DELETE
		public boolean excluirFuncionario(int id) {
			Connection conn = null;
			PreparedStatement query = null;
			
			try {
				conn = Conexao.getConnection();
				
				String sql="delete from funcionarios where id=?";
				query=conn.prepareStatement(sql);
				query.setInt(1, id);
				
				int delete = query.executeUpdate();
				
				return delete>1;
				
			}catch (Exception e) {
				e.printStackTrace();
				return false;
			}
		}
		
		
	}
