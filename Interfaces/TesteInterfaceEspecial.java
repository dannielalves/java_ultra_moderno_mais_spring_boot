interface ExemploInterfaceEspecial {
	//Método abastrato comum (é obrigado implementar na classe)
	void metodoAbastrato();

	//Método default
	default void metodoDefault() {
	 System.out.println("Este é um método default na interface");
	}

	//Método static
	static void metodoStatic() {
		System.out.println("Este é um método static na interface");
	}
}

class TesteInterfaceEspecial implements ExemploInterfaceEspecial {
	public void metodoAbastrato(){
		System.out.println("Implementação do método abastrato.");
	}

	public static void main(String[] args){

		TesteInterfaceEspecial exemplo = new TesteInterfaceEspecial();
		exemplo.metodoAbastrato();
		exemplo.metodoDefault();	
		ExemploInterfaceEspecial.metodoStatic();
	}
}