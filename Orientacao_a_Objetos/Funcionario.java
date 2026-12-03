public class Funcionario {
	//Variáveis membros
	String nome;
	String cargo;
	int idade;

	public static void main(String[] args) {
			Funcionario funcionario1 = new Funcionario();

			funcionario1.nome = "Daniel Alves";
			funcionario1.cargo = "Programador FullStack";
			funcionario1.idade = 28;

			Funcionario funcionario2 = new Funcionario();
			funcionario2.nome = "Romário Gomes";
			funcionario2.cargo = "Técnico em TI";
			funcionario2.idade = 24;


			System.out.printf("Nome: %s%nCargo: %s%nIdade: %d%n", funcionario1.nome, funcionario1.cargo, funcionario1.idade);	
			System.out.printf("Nome: %s%nCargo: %s%nIdade: %d%n", funcionario2.nome, funcionario2.cargo, funcionario2.idade);	

	}
}