/*
7 - Cadastro de alunos com CPF único
Crie uma classe Aluno com: nome e cpf
Agora: Armazene em um HashSet
Garanta que não existam CPFs duplicados
*/

import java.util.Objects;

public class Aluno {
    private String nome;
    private String cpf;

    //Constructor:
    public Aluno(String nome, String cpf) {
        this.nome = nome;
        this.cpf = cpf;
    }
    //get:

    public String getNome() {
        return nome;
    }

    public String getCpf() {
        return cpf;
    }
    //equals e hashCode:
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Aluno aluno = (Aluno) o;
        return Objects.equals(cpf, aluno.cpf);
    }

    @Override
    public int hashCode() {
        return Objects.hash(cpf);
    }

    @Override
    public String toString() {
        return "Aluno{ " +
                "nome: '" + nome + '\'' +
                ", cpf: '" + cpf + '\'' +
                '}';
    }
}
