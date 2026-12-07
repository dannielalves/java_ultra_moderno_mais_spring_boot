interface SerVivo {
	void respirar(); //Método abstrado [Mesmo que que não tenha modificador de acesso explicito ele é public]
}

interface Animal extends SerVivo {
	String DESCRICAO = "Animal é um ser vivo importante";
	public static final String INFO = "Todo Animal tem células"; //O uso de (public static final) fica implícito
	public abstract void fazerSom(); //Método abstrado [Mesmo que que não tenha modificador de acesso explicito ele é public]
}


// Classe Cachorro que implementa a interface Animal

class Cachorro implements Animal {
	public void fazerSom() {
		System.out.println("O cachorro faz: Au Au!");
	}
	public void respirar(){
		System.out.println("O cachorro respira!");
	}
}

//Classe gato que também implementa a interface Animal

class Gato implements Animal {
	public void fazerSom(){
		System.out.println("O gato faz: Miau Miau!");
	}
	public void respirar(){
		System.out.println("O gato respira!");
	}

}

public class TesteInterface2{

	public static void main(String[] args) {
			Cachorro cachorro = new Cachorro();
			cachorro.fazerSom(); //Deve imprimir "O cachorro faz: Au Au!"

			Gato gato = new Gato();
			gato.fazerSom(); //Deve imprimir "O gato faz: Miau Miau!"
			System.out.println("Descrição Gato: " + gato.DESCRICAO);
			System.out.println("Info de Gato: " + gato.INFO);
			System.out.println("Descrição da Interface Animal: " + Animal.DESCRICAO);
			cachorro.respirar();
			gato.respirar();


}}

