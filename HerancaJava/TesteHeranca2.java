class Animal {
	
	public void fazerSom(){
		
		System.out.println("O animal faz um som");
	}
}

class Cachorro extends Animal {
	//Sobrescrita de método (Method Overriding)
	@Override
	public void fazerSom() {		
		System.out.println("O cachorro late");
	}
}


public class TesteAnnotation{
	public static void main(String[] args){

		Cachorro dog = new Cachorro();

		dog.fazerSom();

	
	}
}

