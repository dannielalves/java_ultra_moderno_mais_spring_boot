class Contador {
	static int contagem = 0; //variável membro como static
			int numero = 0;

	public Contador (int num) {
		contagem++;
		numero += num;
	}


	public void incrementar() {
    numero++;
    contagem++;
	}
}
/*Membros Estáticos em Java
	Pertencem à classe e não ao objeto
	Podem ser acessados pelo nome da classe
	Compartilham o mesmo membro estático
*/
public class TesteContador {
	public static void main(String[] args) {

		Contador c1 = new Contador(4);
		Contador c2 = new Contador(5);
		c1.incrementar();

		System.out.println("c1.numero =" + c1.numero); //4
		System.out.println("c2.numero =" + c2.numero); //5
		System.out.println("Contador.contagem =" + Contador.contagem); //3


/*
		System.out.println("Variável 'número' que não é static do objeto c1 = " + c1.numero);
		System.out.println("Variável 'número' que não é static do objeto c2 = " + c2.numero);
		System.out.println("Variável 'número' que não é static do objeto c3 = " + c3.numero);
*/

	}
}