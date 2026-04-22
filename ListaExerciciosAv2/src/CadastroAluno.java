import java.util.HashSet;

public class CadastroAluno {
    static void main(String[] args) {
        HashSet<Aluno> alunos = new HashSet<>();

        alunos.add(new Aluno("Anne","123456789"));
        alunos.add(new Aluno("Beatriz","234567891"));
        alunos.add(new Aluno("Eduarte","345678912"));
        alunos.add(new Aluno("Stenio","456789123"));

        System.out.println("Alunos cadastrados: ");
        for (Aluno aluno : alunos) {
            System.out.println(aluno);
        }
    }
}
