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

	public void aumentarSalario(double valor){
		salario += valor;
	}
}
