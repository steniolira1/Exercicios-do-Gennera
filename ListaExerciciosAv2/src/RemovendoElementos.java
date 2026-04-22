/*
2 - Removendo elementos
    Crie um ArrayList:
    Adicione 10 números;
    Remova todos os números pares;
    Exiba a lista final;
    Dica: use removeIf();
*/

import java.util.ArrayList;

public class RemovendoElementos {
    static void main(String[] args) {
        ArrayList<Integer> numeros = new ArrayList<>();

        for (int i =1; i <= 10; i++) {
            numeros.add(i);
        }
        numeros.removeIf(numero -> numero % 2 == 0);
        System.out.println("Lista final: ");
        System.out.println(numeros);
    }
}
