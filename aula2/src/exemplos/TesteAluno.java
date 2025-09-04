package exemplos;

public class TesteAluno {

	public static void main(String[] args) {
		Aluno aluno1 = new Aluno();
		aluno1.matricula = 123;
		aluno1.nome = "Hugo";
		aluno1.email = "hugosamerico@gmail.com";
		
		Aluno aluno2 = new Aluno();
		aluno2.matricula = 321;
		aluno2.nome = "Igor";
		aluno2.email = "igorsamerico@gmail.com";
		
		System.out.println(aluno1.matricula + "-" + aluno1.nome);
	}

}
