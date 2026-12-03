public class FuncionarioCD{
	//Variáveis membro
	String nome;
	String cargo;
	int idade;

	//Contrutor Normal (com argumentos)
		FuncionarioCD(String nome, String cargo, int idade){
			this.nome = nome;
			this.cargo = cargo;
			this.idade = idade;
		};

	//Construtor Defalt
		FuncionarioCD(){
		};

	//Outro contrutror 
		FuncionarioCD(String nome, String cargo){
			this.nome = nome;
			this.cargo = cargo;
		}	
	//Acima temos três contrutores, o que caracteriza sobrecarga de contrutores	
	public static void main(String[] arg) {

		//Criando um Funcionario com o contrutor Normal (com argumentos)
		FuncionarioCD funcionario001 = new FuncionarioCD("Romário", "Técnico em TI", 25);

		//Criando um Funcionario com o construtor Defalt (sem argumentos)

		FuncionarioCD funcionario002 = new FuncionarioCD();
		funcionario002.nome = "Maria";
		funcionario002.cargo = "Gerente";
		funcionario002.idade = 50;

		//Imprimindo os dois funcionarios

		System.out.printf("Nome: %s - Cargo: %s - Idade: %d%n", funcionario001.nome, funcionario001.cargo, funcionario001.idade);
		System.out.printf("Nome: %s - Cargo: %s - Idade: %d%n", funcionario002.nome, funcionario002.cargo, funcionario002.idade);

	}
}