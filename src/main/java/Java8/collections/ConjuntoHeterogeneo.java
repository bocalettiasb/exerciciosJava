package Java8.collections;

import java.util.HashSet;
import java.util.Set;

public class ConjuntoHeterogeneo {

    // Conjunto Heterogeneo -> Conjunto com tipos bagunçados
    //    SET -> HashSet
    //		- Não ordenado (por padrão). Mas tem o SortedSet, que é um conjunto ordenado
    //		- Não indexado. Não é possível acessar pelo índice. Ex: nums.get(1)
    //      - Não aceita repetição. Ou seja, não consegue colocar dois elementos dentro de um SET que são iguais
    //		- Ele é um conjunto. Então é possível fazer uma união de dois conjuntos, intersecção de dois conjuntos.
    //      Pode ser Heterogêneo(não é a forma ideal, pois trabalhar com muitos tipos diferentes acaba trazendo
    //      mais desorganização) ou homogêneo

    @SuppressWarnings({"rawtypes", "unchecked"}) // Usado para parar os warnings do HashSet, pois estamos fazendo heterogêneo
    public static void main(String[] args) {

        //  Adicionando elementos
        HashSet conjuntoA = new HashSet();
        conjuntoA.add(1.2);      //  Automaticamente converte double -> Double
        conjuntoA.add(true);     //  Automaticamente converte boolean -> Boolean
        conjuntoA.add("Teste");  //  String
        conjuntoA.add(1);        //  Automaticamente converte int -> Integer
        conjuntoA.add('x');      //  Automaticamente converte char -> Character

        System.out.println("Tamanho é " + conjuntoA.size());

        conjuntoA.add("teste"); // Ele vai adicionar no conjuntoA, pois "Teste" é diferente de "teste"
        System.out.println("Tamanho é " + conjuntoA.size());

        conjuntoA.add("teste"); // Ele não vai adicionar no conjuntoA, pois "teste" ja existe no conjuntoA
        System.out.println("Tamanho é " + conjuntoA.size());

        // Removendo elementos
        // Se ele conseguir remover algo, retorna verdadeiro
        // Senão, retorna falso
        System.out.println(conjuntoA.remove("teste123")); // Retornará false, pois não existe este elemento no conjuntoA
        System.out.println(conjuntoA.remove("teste")); // Retornará true, pois existe
        System.out.println("Tamanho é " + conjuntoA.size()); // Apenas mostrando que o elemento foi removido

        // Procurando elementos -> contains
        // Retorna false, quando não existe o elemento no conjuntoA
        // Retorna true, se existe
        System.out.println(conjuntoA.contains('y')); // Retornará false, pois não existe este elemento no conjuntoA
        System.out.println(conjuntoA.contains('x')); // Retornará true, pois existe

        // É possível
        Set conjuntoB = new HashSet();
        conjuntoB.add(1);
        conjuntoB.add(2);
        conjuntoB.add(3);
        System.out.println(conjuntoB + " -> conjuntoB");     // Apenas mostrando que foi adicionado no conjuntoB
        System.out.println(conjuntoA + " -> conjuntoA"); // Mostrando o conteúdo do conjuntoA

        HashSet conjuntoC;
        conjuntoC = (HashSet)conjuntoA.clone();
        System.out.println(conjuntoC + " -> conjuntoC"); // Mostrando o conteúdo do conjuntoC

        conjuntoA.addAll(conjuntoB); // Fez a união dos conjuntoA e conjuntoB
        System.out.println(conjuntoA + " -> conjuntoA"); // Mostrando o conteúdo do conjuntoA

        conjuntoC.retainAll(conjuntoB); // Vai fazer a intersecção dos dois conjuntos. Deixando apenas o que o outro tem
        System.out.println(conjuntoC + " -> conjuntoC"); // Mostrando o conteúdo do conjuntoC

        conjuntoC.clear(); // Limpando o conjunto
        System.out.println(conjuntoC + " -> conjuntoC"); // Mostrando o conteúdo do conjuntoC
    }

}
