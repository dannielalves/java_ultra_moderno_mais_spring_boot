public class VarEmJava {
	public static void main(String[] args) {

		/*Exemplos
		var numero = 10; //inferência int
		var usuario = new Usuario(); //inferência ao tipo Usupario
		*/

		var var = 256; //inferência int
		byte numero2 = (byte) var;
		System.out.printf("Valor do var =  %d%n", var);
		System.out.printf("Valor do número2 = %d", numero2);

	}
}