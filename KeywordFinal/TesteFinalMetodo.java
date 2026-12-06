class ExemploFinal{
	
	//Definição de constante - uso de 'final'
	final int CODIGO_FIXO = 10;

	//Método final
	final void meuMetodo(){
		System.out.println("Este é um método final.");
	}
}

public class TesteClassFinal extends ExemploFinal {

	public static void main(String[] args) {

			ExemploFinal testeFinal = new ExemploFinal();

			testeFinal.meuMetodo();
	}
}