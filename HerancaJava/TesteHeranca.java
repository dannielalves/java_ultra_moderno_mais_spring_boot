class Animal {
	private String nome;
	public void comer(String nome){
		this.nome = nome;
		System.out.println("O " + nome +" come");
	}
}

class Cachorro extends Animal {
	private String nome;
	public void latir(String nome) {
		this.nome = nome;
		System.out.println("O cachorro " + nome + " late");
	}
}


public class TesteHeranca{
	public static void main(String[] args){

		Cachorro joteli = new Cachorro();

		joteli.latir("Bilu");
		joteli.comer("Joteli");
	}
}

