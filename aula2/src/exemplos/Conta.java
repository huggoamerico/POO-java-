package exemplos;

public class Conta {
	//atributos
	int numero;
	String titular;
	double saldo;
	//Comportamentos da classe - Metodos
	
	// metodo sem retorno
	public void deposito (double valor) {
		saldo = saldo + valor;
		System.out.println("Deposito efetuado com sucesso!");
	}
	// metodo com retorno 
	public boolean saque (double valor) {
		if (saldo >= valor) {
			saldo = saldo - valor;
			System.out.println("Saque efetuado!");
			return true;
		}else {
			System.out.println("Saque nao efetuado!");
			return false;
		}
	}
}
