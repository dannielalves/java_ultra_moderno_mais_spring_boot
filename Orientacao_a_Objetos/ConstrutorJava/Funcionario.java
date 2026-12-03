public class Funcionario {

	String nome;
	String cargo;
	int idade;

	//Este é o Contrutor
	Funcionario(String nome, String cargoInit, int idade){
		this.nome = nome; //o this se refere a uma variável membro
		cargo = cargoInit; //Se a variavel membro tiver um nome diferente da variavel do construtor, omita o this
		this.idade = idade;
	};


	public static void main(String[] args) {

		Funcionario funcionario1 = new Funcionario("Daniel Alves", "Programador FullStack", 28);

		System.out.printf("Nome: %s%nCargo: %s%nIdade: %d%n", funcionario1.nome, funcionario1.cargo, funcionario1.idade);

	}
}