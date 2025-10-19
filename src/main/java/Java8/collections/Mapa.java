package Java8.collections;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

public class Mapa {

    public static void main(String[] args) {

//        Map
//            - Chave/valor. Como se fosse uma tabela com duas colunas
//            - Chave não aceita repetição
//            - Valor aceita repetição

        Map<Integer, String> usuarios = new HashMap<>();
        usuarios.put(1, "Gustavo"); // Adiciona, caso não exista OU substitui, caso exista
        usuarios.put(1, "Roberto");
        usuarios.put(20, "Ricardo");
        usuarios.put(3, "Rafaela");
        usuarios.put(4, "Rebeca");
        usuarios.put(10, "Raquel");

        System.out.println(usuarios.size());    // Retorna o tamanho do Map
        System.out.println(usuarios.isEmpty()); // Retorna se o Map esta vazio

        System.out.println(usuarios.keySet()); // Retorna o conjunto das chaves. Ele não mantém de forma ordenada. Ex: [1, 3, 20, 4]
        System.out.println(usuarios.values()); // Retorna o conjunto dos valores. Ele não mantém de forma ordenada. Ex: [Roberto, Rafaela, Ricardo, Rebeca]
        System.out.println(usuarios.entrySet()); //Retorna o conjunto de chave=valor. Ex: [1=Roberto, 3=Rafaela, 20=Ricardo, 4=Rebeca]

        System.out.println(usuarios.containsKey(20));         // Verifica se contém a chave informada no Map
        System.out.println(usuarios.containsValue("Rebeca")); // Verifica se contém o valor informado no Map

        System.out.println(usuarios.get(20));// Pega o valor a partir da chave

        // Removendo um elemento a partir da chave
        System.out.println(usuarios.remove(1));// Caso a chave seja válida, retornará o valor. Caso inválida retornará null
        System.out.println(usuarios.remove(5));

        // Outra forma de remover um elemento a partir da chave e valor
        System.out.println(usuarios.remove(10, "Raquel"));// Caso esteja válido, retornará true. Caso inválido retornará falso
        System.out.println(usuarios.remove(4, "XXX"));

        // Formas de percorrer o Map
        System.out.println("***** - Primeira forma de percorrer o Map - *****");
        for (int chave: usuarios.keySet()){
            System.out.println(chave);
        }

        System.out.println("***** - Segunda forma de percorrer o Map - *****");
        for (String valores: usuarios.values()){
            System.out.println(valores);
        }

        System.out.println("***** - Terceira forma de percorrer o Map - *****");
        for (Entry<Integer, String> registro: usuarios.entrySet()){
            System.out.print(registro.getKey() + " => ");
            System.out.println(registro.getValue());
        }
    }

}
