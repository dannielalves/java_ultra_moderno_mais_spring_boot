class InformarRegras {
	@Deprecated
	public void mostrarRegraParaAposentadoria() {
		System.out.println("Regras para aposentadoria");
	}

	public void mostrarNovasRegrasParaAposentadoria() {
		System.out.println("Novas Regras para aposentadoria");
	}
}

public class Previdencia {
	public static void main(String[] args) {
		InformarRegras	regras = new InformarRegras();

		//Uso do método obsoleto (deprecated)

		regras.mostrarRegraParaAposentadoria();

		//Uso do Novo método
		regras.mostrarNovasRegrasParaAposentadoria();
	}
}