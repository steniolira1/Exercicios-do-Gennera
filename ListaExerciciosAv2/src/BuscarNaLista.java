/*
3 - Busca na lista
    Crie uma lista de produtos (String):
    Verifique se um produto informado pelo usuário existe;
    Mostre a posição dele;
    Use: contains() e indexOf();
*/

import java.util.ArrayList;
import java.util.Scanner;

public class BuscarNaLista {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        ArrayList<String> produtos = new ArrayList<>();
        produtos.add("");
        produtos.add("pão");
        produtos.add("mussarela");
        produtos.add("presunto");
        produtos.add("hamburguer");
        produtos.add("alface");
        produtos.add("tomate");
        produtos.add("cebola");

        System.out.println("Digite o nome do produto: ");
        String produtoInformado = scanner.nextLine();

        if (produtos.contains(produtoInformado)){
            int posicao = produtos.indexOf(produtoInformado);
            System.out.println("Produto encontrado!");
            System.out.println("Posição na lista:" + posicao);
        } else {
            System.out.println("Produto não encontrado.");
        }

        scanner.close();
    }
}
