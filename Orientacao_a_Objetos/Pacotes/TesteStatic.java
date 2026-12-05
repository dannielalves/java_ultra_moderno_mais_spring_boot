

public class TesteStatic {

	public static void exibirValor(int a) {
		System.out.println("O valor do inteiro é: " + a);
	}

	public static void exibirValor(String str){
		System.out.println("A String é: " + str);
	}

	public static void main(String[] args){

		TesteStatic ts = new TesteStatic(); //Quando o método não é static temos que instanciar um novo

		// TesteStatic.exibirValor(10); //Posso chamar o método assim
		// ts.exibirValor(10); //Ou posso chamar assim. 

		exibirValor(15);
		exibirValor("Estou aprendendo java");

	}
}

