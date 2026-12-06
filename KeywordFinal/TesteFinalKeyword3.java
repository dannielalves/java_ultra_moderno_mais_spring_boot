class ExemploFinal{
	
	//Definição de constante - uso de 'final'
	final int CODIGO_FIXO = 10;

	//Método final
	final void meuMetodo(){
		System.out.println("Este é um método final.");
	}
}

public class TesteFinalKeyword3 {
	public static void main(String[] args) {
			ExemploFinal testFinal = new ExemploFinal();

			final int testeFinalVariableLocal = 777; // ao definir com 'final' não podemos alterar
			testeFinalVariableLocal = 333;
			System.out.println("Valor da variável local : " + testeFinalVariableLocal);
			//testFinal.CODIGO_FIXO = 555; //Erro de compilação, não podemos fazer isso!
			System.out.println("Valor da constanate: " + testFinal.CODIGO_FIXO);
			testFinal.meuMetodo();
	}
}