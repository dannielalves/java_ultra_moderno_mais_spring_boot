abstract class Carro {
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
			CarroF1 carrof1 = new CarroF1();
			Caminhao caminhao = new Caminhao();


			carrof1.acelerar();
			carrof1.frear();

			caminhao.acelerar();
			caminhao.frear();

	}
}