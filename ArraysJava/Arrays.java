
public class Arrays{
	public static void main(String[] args){

		int[] meuArray; //Declaração de Arrays
		int meuArray2[]; //Também pode ser declarado assim

		meuArray = new int[3]; //Criação do Array de 3 posições
		meuArray[0] = 5;
		meuArray[1] = 8;
		meuArray[2] = 2;

		meuArray = new int[]{5, 8, 2}; //Cria e preenche o array com valores (equivalente as 4 linhas anteriores)
		//Como o array tem o mesmo nome, irá substituir as linhas anteriores

		for(int i = 0; i < meuArray.length; i++){
			System.out.printf("meuArray[%d] = %d%n", i, meuArray[i]);
		}

		//Alterar Elemento do Array
		meuArray[0] = 10;

		System.out.println("Valor alterado do meuArray[0] = " + meuArray[0]);



	}
}