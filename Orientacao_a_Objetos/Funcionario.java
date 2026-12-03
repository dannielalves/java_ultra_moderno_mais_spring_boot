public class Funcionario {
	//Variáveis membros
	String nome;
	String cargo;
	int idade;

	public static void main(String[] args) {
			Funcionario funcionario = new Funcionario();

			funcionario.nome = "Daniel Alves";
			funcionario.cargo = "Programador FullStack";
			funcionario.idade = 28;

			System.out.printf("Nome: %s%nCargo: %s%nIdade: %d", funcionario.nome, funcionario.cargo, funcionario.idade);	

	}
}