/*
1 - Lista de nomes
    Crie um programa que:
    Armazene 5 nomes em um ArrayList;
    Exiba todos os nomes;
    Exiba o tamanho da lista.
*/

import java.util.ArrayList;

public class ListaDeNomes {
    static void main(String[] args) {
        ArrayList<String> nomes = new ArrayList<>();

        nomes.add("Stenio");
        nomes.add("Anne");
        nomes.add("Beatriz");
        nomes.add("Bia");
        nomes.add("Lucia");

        System.out.println("Nomes da lista: ");
        for (String nome : nomes) {
            System.out.println(nome);
        }

        System.out.println("Tamanho da lista: " + nomes.size());
    }
}
