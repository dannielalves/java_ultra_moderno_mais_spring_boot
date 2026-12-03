public class Bolo {

	int quantidadeDeAcucar;

	public static void main(String[] args) {

		Bolo boloDeChocolate = new Bolo();

		boloDeChocolate.quantidadeDeAcucar = 200;

		Bolo boloDeBauninha = new Bolo();

		boloDeBauninha.quantidadeDeAcucar = 150;

		System.out.println("Quantidade de açúcar do bolo de chocolate: " + boloDeChocolate.quantidadeDeAcucar);
		System.out.println("Quantidade de açúcar do bolo de bauninha: " + boloDeBauninha.quantidadeDeAcucar);
		
	}
}