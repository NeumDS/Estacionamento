
import java.sql.Time;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import java.util.Scanner;

import PlateDAO.Plate;
import PlateGetSet.PlateGetSeter;
public class Main {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner = new Scanner(System.in);		
		Plate plate = new Plate();
		
		
		
		int opcao = 0;
		int ocupadas = plate.maxCap();
		int livres = MAXCAPACITY - ocupadas;
		while (opcao != 5) {
			System.out.println("\n======== ESTACIONAMENTO ========");
			System.out.println("================================");
			System.out.println("Vagas ocupadas: " + ocupadas + "/" + MAXCAPACITY );
			System.out.println("Vagas disponíveis: " + livres);
			System.out.println("1 - Entrada de veiculo");
			System.out.println("2 - Saida de veiculo ");
			System.out.println("3 - Listar veiculos no estacionamento");
			System.out.println("4 - Procurar veiculo");
			System.out.println("5 - Sair");
			System.out.println("================================");
			opcao = Integer.parseInt(scanner.nextLine());
			
			switch (opcao) {
			case 1:
				adicionarPlaca (scanner, plate);
				break;
			case 2:
				sairEstacionamento (scanner, plate);
				break;
			case 3:
				listPlateParking(plate);
				break;
			case 4:
				searchVeich(scanner, plate);
				break;
			case 5:
				System.out.println("Ok, até a próxima");
				break;
			default:
				System.out.println("Opção inválida");
			}
		}
			scanner.close();
	}
	
		private static final int MAXCAPACITY = 2;
	
		public static void adicionarPlaca (Scanner scanner, Plate plate) {
			System.out.println("Digite a placa: ");
			String Namep = scanner.nextLine();
			
			if (plate.maxCap() >= MAXCAPACITY) {
				System.out.println("Estacionamento Lotado!");
				return;
			}
			if (Namep.length() != 7) {
				System.out.println(" A placa deve conter 7 caracteres!");
				return;
			}
			
			PlateGetSeter existente = plate.searchPlate(Namep);
			
			if(existente != null) {
				System.out.println("Essa placa já esta no estacionamento! ");
				return;
			}
			
			Timestamp horarioEntrada = Timestamp.valueOf(LocalDateTime.now());
						
			System.out.println("Horário de entrada " + horarioEntrada);
			
			PlateGetSeter plategetseter = new PlateGetSeter (Namep);
			
			plategetseter.setEntryHour(horarioEntrada);
			
			plate.create(plategetseter);
		}
		
		public static void sairEstacionamento (Scanner scanner, Plate plate) {
			if (plate.maxCap() == 0) {
				System.out.println("Não há nenhum veiculo estacionado no momento");
				return;
			}
			System.out.println("Digite a placa para dar saida: ");
			String placa = scanner.nextLine();
			
			PlateGetSeter veiculo = plate.searchPlate(placa);
			
			if (veiculo == null) {
				System.out.println("Placa não encontrada ou veiculo ja saiu do estacionamento.");
				return;
			}
			
			Timestamp saida = Timestamp.valueOf(LocalDateTime.now());
			
			plate.registerexit(placa, saida);
			
			double valor = plate.calculateValue(placa);
			
			if (valor == 0) {
				System.out.println("Você esta no tempo de carencia!! Boa viagem.");
			} else {
					System.out.printf("Valor a pagar: R$ %.2f%n", valor);
			}
		}
		
		public static void searchVeich (Scanner scanner, Plate plate) {
			System.out.println("Digite a placa do veiculo: ");
			String Namep = scanner.nextLine();
			
			PlateGetSeter placa = plate.searchPlatePark(Namep);
			Time horarioEntrada = Time.valueOf(LocalTime.now());
			
			if (placa == null) {
				System.out.println("Placa não encontrada");
			} else if (placa.isEstacionado()) {
				System.out.println("Status: Estacionado, entrou as: " + horarioEntrada);
			} else {
				System.out.println("Status: Não estacionado.");
			}
			
		}
		
		private static void listPlateParking (Plate plate) {
			List<PlateGetSeter> plates = plate.listPlates();
			
			if(plates.isEmpty()) {
				System.out.println("Nenhum veículo estacionado");
				return;
			}
			System.out.println("=== Lista de veículos ===");
			System.out.println("Placa\tEntrada");
			System.out.println("-".repeat(20));
			
			for (PlateGetSeter p : plates) {
				System.out.println(p.getNamep() + "\t" + p.getEntryHour());
			}
		}
		

	/* (non-Java-doc)
	 * @see java.lang.Object#Object()
	 */
	public Main() {
		super();
	}

}