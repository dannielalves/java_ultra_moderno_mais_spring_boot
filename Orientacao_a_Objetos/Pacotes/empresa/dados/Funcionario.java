package empresa.dados; //Declaração do pacote

public class Funcionario {
	private String nome; //Encapsulamento usando private
	private double salario;

	public Funcionario(String nomeInit, double salarioInit){
		nome = nomeInit;
		salario = salarioInit;
	};

	//Métodos

	public String obterInfo() {
		return "Nome: " + nome + ", Salário: R$ " + salario;
	};

	//Passagem por valor dentro do método
	public void aumentarSalario(double valor){
		salario += valor;
	}

	//Passagem por referência
	public void alterarQualquerSalario(Funcionario func, double novoSalario){
			func.salario = novoSalario;
	}

	//Sobrecarga de Métodos

	public void aumentarSalario(int porcentagem){
			salario += salario * porcentagem / 100;
	}
}
