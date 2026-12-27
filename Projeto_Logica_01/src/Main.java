
public class Main {
	
	//O main começa como a base de tudo
	//método pode ser private ou public
	//Se for método static pode chamar ele em qualquer lugar se for normal, você vai ter algumas limitações
	
	public static void main(String[] args) {
		/*System.out.println("Hello World");*/ //Aqui usamos do método main comum e static
		/*printHelloWorld();*/ //Nesse formato vai dar erro devido a você não pode chamar um método normal dentro do contexto static
		/*Utils.printHelloWorld(); //Assim ela é corrigida pois o método da classe passa a ser static também, podendo ser chamada dentro de outro método static também*/
		
		//Agora vamos chamar a classe de Utils e seu método criando ele dentro da main
		Utils utils = new Utils();
		utils.numero = 24;
		System.out.println(utils.numero);
		
		Utils utils2 = new Utils();
		System.out.println(utils2.numero);
	}

}
