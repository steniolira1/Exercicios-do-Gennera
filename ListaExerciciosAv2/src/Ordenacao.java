/*
5 - Ordenação Usando a classe Pessoa:
Ordene a lista por nome
Depois ordene por idade
Use: Collections.sort()
 */

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class Ordenacao {
    static void main(String[] args) {
        ArrayList<Pessoa> pessoas = new ArrayList<>();

        pessoas.add(new Pessoa("Carlos",25));
        pessoas.add(new Pessoa("Erick", 29));
        pessoas.add(new Pessoa("Isabel",25));
        pessoas.add(new Pessoa("Isadora",28));

        Collections.sort(pessoas, Comparator.comparing(Pessoa::getNome));
        System.out.println("Ordenado por nome: ");
        for (Pessoa pessoa : pessoas){
            System.out.println(pessoa);
        }

        Collections.sort(pessoas, Comparator.comparingInt(Pessoa::getIdade));
        System.out.println("\nOrdenado por idade: ");
        for (Pessoa pessoa : pessoas) {
            System.out.println(pessoa);
        }

    }
}
