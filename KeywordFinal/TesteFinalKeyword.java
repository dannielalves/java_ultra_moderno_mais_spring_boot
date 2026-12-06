class ExemploFinal{
	
	//Definição de constante - uso de 'final'
	final int CODIGO_FIXO = 10;

	//Método final
	final void meuMetodo(){
		System.out.println("Este é um método final.");
	}
}

public class TesteFinalKeyword {
	public static void main(String[] args) {
			ExemploFinal testFinal = new ExemploFinal();
			
			System.out.println("Valor da constanate: " + testFinal.CODIGO_FIXO);
			testFinal.meuMetodo();
	}
}