final class ExemploFinal{  //Ao marcar a classe como "final" não pode extends essa classe
	
	//Definição de constante - uso de 'final'
	final int CODIGO_FIXO = 10;

	//Método final
	final void meuMetodo(){
		System.out.println("Este é um método final.");
	}
}
			//erro ao extends a classe 'final'
public class TesteClassFinal extends ExemploFinal {

	public static void main(String[] args) {

			ExemploFinal testeFinal = new ExemploFinal();

			testeFinal.meuMetodo();
	}
}