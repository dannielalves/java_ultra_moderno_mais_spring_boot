public class VarEmJava {
	public static void main(String[] args) {

		/*Exemplos
		var numero = 10; //inferência int
		var usuario = new Usuario(); //inferência ao tipo Usupario
		*/

		var numero = 256; //inferência int
		byte numero2 = (byte) numero;
		System.out.printf("Valor do número =  %d%n", numero);
		System.out.printf("Valor do número2 = %d", numero2);

	}
}