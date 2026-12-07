abstract class Carro {
	int codigo = 10;
	abstract void acelerar();

	void frear(){
	 	System.out.println("O carro está freando");
	}
}

class CarroF1 extends Carro {
	void acelerar() {
		System.out.println("O carro de F1 está acelerando muito rapidamente...");
	}
}

class Caminhao extends Carro {
	void acelerar() {
		System.out.println("O caminhão está acelerando lentamente...");
	}
}

public class TestAbstract2 {
	public static void main(String[] args) {
			
			Caminhao caminhao = new Caminhao();

			CarroF1 carrof1 = new CarroF1();


			System.out.println("O código do caminhão: " + caminhao.codigo);
			caminhao.codigo = 55;
			System.out.println("O codigo do carrof1: "+ carrof1.codigo);
			System.out.println("O códido do caminhão: "+ caminhao.codigo);
			System.out.println("O codigo do carrof1: "+ carrof1.codigo);
			caminhao.acelerar();
			caminhao.frear();

	}
}