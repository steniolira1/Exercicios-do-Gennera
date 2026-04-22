/*6 - Lista sem repetição:
    Crie um HashSet: Adicione nomes (incluindo duplicados);
    Mostre que os repetidos não são armazenados.

*/

import java.util.HashSet;

public class ListaSemRepeticao {
    static void main(String[] args) {
        HashSet<String> nomes = new HashSet<>();

        nomes.add("Anne");
        nomes.add("Bruno");
        nomes.add("Carlos");
        nomes.add("Anne");
        nomes.add("Beatriz");

        System.out.println("Nomes armazanados: ");
        System.out.println(nomes);
    }
}
