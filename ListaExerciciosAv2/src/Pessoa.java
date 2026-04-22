/*
4 - Cadastro de Pessoas
    Crie uma classe Pessoa com:
        nome e idade.
    Agora:
        Armazene várias pessoas em um ArrayList;
        Liste apenas pessoas maiores de idade.
 */
public class Pessoa {

    private String nome;
    private int idade;

    public Pessoa (String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
    }

    public String getNome () {
        return nome;
    }

    public int getIdade () {
        return idade;
    }

    @Override
    public String toString() {
        return
                "nome: '" + nome + '\'' +
                ", idade: " + idade;
    }
}
