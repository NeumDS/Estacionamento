package PlateDAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import Connection.ConnectionFactory;
import PlateGetSet.PlateGetSeter;


public class Plate {

	public void create(PlateGetSeter plategetseter) {
		
		String sql = "insert into Plate (NameP, EntryHour) Values (?, ?)";
		
		try(
				Connection conn = ConnectionFactory.getConnection();
				PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) { 
			stmt.setString(1, plategetseter.getNamep());
			stmt.setTimestamp(2, plategetseter.getEntryHour());
			
			stmt.execute();
			ResultSet rs = stmt.getGeneratedKeys();
			if (rs.next()) {
				plategetseter.setId(rs.getInt(1));
			}
			System.out.println("Veiculo adicionado com sucesso! ID " + plategetseter.getId());
		}catch (SQLException e) {
			// TODO: handle exception
			throw new RuntimeException("Erro ao adicionar o veiculo", e.getCause());
		}
	}
	
	public PlateGetSeter searchPlate(String placa) {
		String sql = "select * from Plate where NameP = ? AND LeftHour IS null";
	
		try(
				Connection conn = ConnectionFactory.getConnection();
				PreparedStatement stmt = conn.prepareStatement(sql)){
					stmt.setString(1, placa);
					
					stmt.execute();
					ResultSet rs = stmt.executeQuery();
					if (rs.next()) {
						PlateGetSeter placaEncontrada = new PlateGetSeter(rs.getString("NameP"));
						placaEncontrada.setId(rs.getInt("idPlate"));
						placaEncontrada.setEntryHour(rs.getTimestamp("EntryHour"));
						
						return placaEncontrada;
					}
				}catch (SQLException e) {
					// TODO: handle exception
					throw new RuntimeException("Erro ao procurar placa", e.getCause());
				}
		return null;
	}	

		public PlateGetSeter searchPlatePark(String placa) {
			String sql ="select * from Plate where Namep = ? "
					+ " Order by idplate desc "
					+ " limit 1 ";
			
			try(
					Connection conn = ConnectionFactory.getConnection();
					PreparedStatement stmt = conn.prepareStatement(sql)){
				stmt.setString(1, placa);
				
				ResultSet rs = stmt.executeQuery();
				if (rs.next()) {
					PlateGetSeter placaEncontrada = new PlateGetSeter(rs.getString("NameP"));
					placaEncontrada.setId(rs.getInt("idPlate"));
					placaEncontrada.setEntryHour(rs.getTimestamp("EntryHour"));
					placaEncontrada.setLeftHour(rs.getTimestamp("LeftHour"));
					
					return placaEncontrada;
				}
			
				
		}catch (SQLException e) {
			// TODO: handle exception
				throw new RuntimeException("Erro ao encontrar placa", e.getCause());
		}
		return null;
		}
	
	public void registerexit(String placa, Timestamp leftHour) {
		String sql = "update plate set LeftHour = ? where NameP = ? and LeftHour is null";
		
		try(
				Connection conn = ConnectionFactory.getConnection();
				PreparedStatement stmt = conn.prepareStatement(sql)){
					stmt.setTimestamp(1, leftHour);
					stmt.setString(2, placa);
					
					stmt.executeUpdate();
					System.out.println("Veiculo retirado com sucesso!");
		}catch (SQLException e){
			// TODO: handle exception
			throw new RuntimeException("Erro ao adicionar o veiculo", e.getCause());
		}
		
	}
			
	public double calculateValue(String placa) {
		String sql = "SELECT CASE WHEN tempo < 15 THEN 0 ELSE tempo END * valor_minuto AS valor_pagar"
				+ " FROM ("
				+ " SELECT Namep,"
				+ " EntryHour,"
				+ " LeftHour,"
				+ " (second(timediff(LeftHour, EntryHour)) / 60)"
				+ " + (MINUTE(TIMEDIFF(LeftHour, EntryHour)))"
				+ " + (HOUR(TIMEDIFF(LeftHour, EntryHour)) * 60) AS TEMPO,"
				+ " 20 / 60 as VALOR_MINUTO"
				+ " FROM Plate "
				+ " WHERE NameP = ? "
				+ " AND LeftHour IS NOT NULL"
				+ " ORDER BY idPlate DESC"
				+ " LIMIT 1 "
				+ " )X "
				;
		
		try(
		Connection conn = ConnectionFactory.getConnection();
				PreparedStatement stmt = conn.prepareStatement(sql)){
					stmt.setString(1, placa);
					
					ResultSet rs = stmt.executeQuery();
					if(rs.next()) {
						return rs.getDouble("valor_pagar");
					}
				}catch (SQLException e){
					// TODO: handle exception
					System.out.println(e.getMessage());
					throw new RuntimeException("Erro ao calcular valor", e);
				}
		return 0;
	}
	
	public int maxCap() {
		String sql = "SELECT COUNT(*) FROM plate WHERE LeftHour IS NULL";	
		
		try(
		Connection conn = ConnectionFactory.getConnection();
				PreparedStatement stmt = conn.prepareStatement(sql);
			ResultSet rs = stmt.executeQuery()){
			
		if (rs.next()) {	
			return rs.getInt(1);
		}
				
		}catch (SQLException e) {
			// TODO: handle exception
			System.out.println(e.getMessage());
			throw new RuntimeException("Erro", e);
		}
		return 0;	
	}

	public List<PlateGetSeter> listPlates() {
		String sql = "SELECT * FROM PLATE WHERE LeftHour IS NULL";
		List<PlateGetSeter> plates = new ArrayList<>();
		
		try (
		Connection conn = ConnectionFactory.getConnection();
				PreparedStatement stmt = conn.prepareStatement(sql);
						ResultSet rs = stmt.executeQuery()){
			
			while (rs.next()) {
				PlateGetSeter plate = new PlateGetSeter(rs.getString("NameP"));
				
				plate.setId(rs.getInt("idPlate"));
				plate.setEntryHour(rs.getTimestamp("EntryHour"));
				
				plates.add(plate);
						
			}
	}	catch (SQLException e) {
		throw new RuntimeException("Erro ao listar clientes", e);
	}
		
		
	return plates;
		}
	
	}

