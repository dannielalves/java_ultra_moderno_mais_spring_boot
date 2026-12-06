interface Animal {
	void fazerSom(); //Método abstrado 
}

// Classe Cachorro que implementa a interface Animal

class Cachorro implements Animal {
	public void fazerSom() {
		System.out.println("O cachorro faz: Au Au!");
	}
}

//Classe gato que também implementa a interface Animal

class Gato implements Animal {
	public void fazerSom(){
		System.out.println("O gato faz: Miau Miau!");
	}
}

public class TesteInterface{

	public static void main(String[] args) {
			Cachorro cachorro = new Cachorro();
			cachorro.fazerSom(); //Deve imprimir "O cachorro faz: Au Au!"

			Gato gato = new Gato();
			gato.fazerSom(); //Deve imprimir "O gato faz: Miau Miau!"

}}

