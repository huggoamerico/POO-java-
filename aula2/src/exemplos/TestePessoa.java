package exemplos;

public class TestePessoa {

	public static void main(String[] args) {
		Pessoa pessoa = new Pessoa ();
		//pessoa.nome = "Ana";
		//pessoa.altura = 1.64;
		//pessoa.peso = 75.6;
		
		pessoa.setNome("Ana");
		pessoa.setAltura(1.56);
		pessoa.setPeso(76.5);
		
		System.out.println(pessoa.getNome());
		
				
		

	}

}
