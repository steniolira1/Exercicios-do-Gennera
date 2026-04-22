/*
8 - Agenda telefônica
Crie um HashMap:
Nome → Telefone Funcionalidades:
Adicionar contato
Buscar telefone pelo nome
Remover contato
 */

import java.util.HashMap;
import java.util.Map;

public class AgendaTelefonica {
    static void main(String[] args) {
        HashMap<String, String> agenda = new HashMap<>();

        agenda.put("Ana", "11111-2222");
        agenda.put("Maria", "22222-2222");
        agenda.put("Braga", "33333-2222");

        String nomeBusca = "Ana";
        if(agenda.containsKey(nomeBusca)){
            System.out.println("Contato de " + nomeBusca + ": " + agenda.get(nomeBusca));
        } else {
            System.out.println("Contato não encontrado.");
        }
        agenda.remove("Maria");
        System.out.println("/nContatos restantes: ");
        for (Map.Entry<String, String> contato : agenda.entrySet()){
            System.out.println(contato.getKey()+"-> "+contato.getValue());
        }
    }
}
