package empresa.dados; //Declaração do pacote

public class Funcionario {
	private String nome;
	double salario;

	private Funcionario(String nomeInit, double salarioInit){
		nome = nomeInit;
		salario = salarioInit;

		System.out.println("Nome: " + nome);
		System.out.println("Salário: "+ salario);
	};

	protected Funcionario(){
		Funcionario func = new Funcionario("Bruna", 1980);
	}
}
