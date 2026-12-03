public class DiaSemana {
	public static void main(String[] args) {
		String dia = "Sáb";

		String tipoDeDia = switch (dia) {
		case "Seg", "Ter","Qua","Qui","Sex" -> "Dia útil";
		case "Sáb","Dom" -> "Final de Semana";	
		default -> "Desconhecido";
		};

		System.out.println("Tipo de dia: " + tipoDeDia);
	}
}