class ExemploFinal{
	
	//Definição de constante - uso de 'final'
	final int CODIGO_FIXO = 10;

	//Método final
	final void meuMetodo(){
		System.out.println("Este é um método final.");
	}
}

public class TesteFinalMetodo extends ExemploFinal {

	//Tentando sobrescrever um método que é 'final'
		final void meuMetodo() {
			System.out.println("Estou tendo sobrescrever um método 'final'");
		}
			//não é possível sobrescrever um médoto final, erro
	public static void main(String[] args) {

			ExemploFinal testeFinal = new ExemploFinal();

			testeFinal.meuMetodo();
	}
}