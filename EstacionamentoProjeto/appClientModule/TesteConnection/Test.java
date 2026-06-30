package TesteConnection;
import java.sql.Connection;

import Connection.ConnectionFactory;


	public class Test {	

		public static void main(String[] args) {
			// TODO Auto-generated method stub
			try (Connection conn = ConnectionFactory.getConnection()) {
				if (conn != null) {
					System.out.println("Conexão realizada com sucesso!");
					System.out.println("Banco " + ConnectionFactory.getConnection().getCatalog());
				}
				
			} catch (Exception e) {
				System.err.println("Erro ao conectar no banco de dados " + e.getMessage());
				System.err.println("Causa " + e.getCause().getMessage());
			}
		}
	}