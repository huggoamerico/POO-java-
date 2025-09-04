package exemplos;

public class Pessoa {
	private String nome;
	private double peso, altura ;
	
	//Metodo para entrada de dados
	public void setNome (String nome) {
		this.nome = nome;
	}
	//metodo para retorno do atributo
	public String getNome() {
		return nome;
	}	
	
	public double getPeso() {
		return peso;
		//condicao aqui
	}
	public void setPeso(double peso) {
		this.peso = peso;
	}
	public double getAltura() {
		return altura;
	}
	public void setAltura(double altura) {
		this.altura = altura;
	}
	
	//Encapsulamento
	private double calcularIMC() {
		return peso/altura*altura;
	}
	public String resultado ( ) {
		if (calcularIMC () < 18.5) {
			return "Abaixo do peso";
		}else if (calcularIMC()<= 24.9) {
			return "Peso ideal";
		}else {
			return "Acima do peso";
		}
	}
}
