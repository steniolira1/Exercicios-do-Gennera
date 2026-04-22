/*
4 - Cadastro de Pessoas
        Crie uma classe Pessoa com:
        nome e idade.
    Agora:
        Armazene várias pessoas em um ArrayList;
        Liste apenas pessoas maiores de idade.
*/
import java.util.ArrayList;

public class CadastroDePessoas {
    static void main(String[] args) {
        ArrayList<Pessoa> pessoas = new ArrayList<>();

        pessoas.add(new Pessoa("Stenio", 30));
        pessoas.add(new Pessoa("Anna",32));
        pessoas.add(new Pessoa("Beatriz", 31));
        pessoas.add(new Pessoa("Anne",29));

        System.out.println("Pessoas maiores de idade: ");
        for (Pessoa pessoa : pessoas) {
            if (pessoa.getIdade() >= 18){
                System.out.println(pessoa);
            }
        }
    }
}
