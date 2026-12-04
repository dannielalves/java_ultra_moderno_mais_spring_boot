import empresa.dados.Funcionario;
import empresa.dados.TestePackage;

public class FolhaDePagamento{

	public static void main(String[] args){

		// Funcionario funcionario1 = new Funcionario("Daniel Alves", 14900.00);
		// Funcionario funcionario2 = new Funcionario("Romário Gomes", 19900.00);
		// System.out.println("Nome: " + funcionario1.nome);
		// Funcionario funcionario3 = new Funcionario();
		// TestePackage tp = new TestePackage();

		//Métodos em Java
		Funcionario funcionario = new Funcionario("Samara", 5000);
		System.out.println(funcionario.obterInfo());
		funcionario.aumentarSalario(500.00);
		System.out.println(funcionario.obterInfo());


		funcionario.alterarQualquerSalario(funcionario, 9000);
		System.out.println(funcionario.obterInfo());

		//Sobrecarga de método
		funcionario.aumentarSalario(10);
		System.out.println(funcionario.obterInfo());

	}
}