/*
9 - Estoque de produtos
Crie um sistema com: Produto (nome)
Quantidade em estoque
Use HashMap: Atualize estoque
Consulte produtos Liste todos
 */
import java.util.HashMap;
import java.util.Map;

public class EstoqueDeProdutos {
    public static void main(String[] args) {
        HashMap<String, Integer> estoque = new HashMap<>();

        estoque.put("Cimento", 50);
        estoque.put("Areia", 30);
        estoque.put("Brita", 20);

        String produtoConsulta = "Cimento";
        if (estoque.containsKey(produtoConsulta)) {
            System.out.println("Estoque de " + produtoConsulta + ": " + estoque.get(produtoConsulta));
        } else {
            System.out.println("Produto não encontrado.");
        }

        estoque.put("Areia", 40);

        System.out.println("\nLista de produtos em estoque:");
        for (Map.Entry<String, Integer> item : estoque.entrySet()) {
            System.out.println("Produto: " + item.getKey() + " | Quantidade: " + item.getValue());
        }
    }
}