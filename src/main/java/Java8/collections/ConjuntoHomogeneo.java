package Java8.collections;

import java.util.HashSet;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeSet;

public class ConjuntoHomogeneo {

    // Conjunto Homogeneo -> Conjunto com tipos comportado
    //    SET -> HashSet
    //		- Não ordenado (por padrão). Mas tem o SortedSet, que é um conjunto ordenado
    //		- Não indexado. Não é possível acessar pelo índice. Ex: nums.get(1)
    //      - Não aceita repetição. Ou seja, não consegue colocar dois elementos dentro de um SET que são iguais
    //		- Ele é um conjunto. Então é possível fazer uma união de dois conjuntos, intersecção de dois conjuntos.
    //      Pode ser Heterogêneo(não é a forma ideal, pois trabalhar com muitos tipos diferentes acaba trazendo
    //      mais desorganização) ou homogêneo

    public static void main(String[] args) {

        System.out.println("******** - HashSet Com String - ********");
        Set<String> listaHashSetString  = new HashSet<>();
        listaHashSetString.add("Ana");
        listaHashSetString.add("Carlos");
        listaHashSetString.add("Luca");
        listaHashSetString.add("Pedro");
        for (String candidato: listaHashSetString){
            System.out.println(candidato); // Como é mostrado, ele não respeita a ordem de inserção
        }

        System.out.println("******** - HashSet Com Integer - ********");
        Set<Integer> listaHashSetInteger  = new HashSet<>();
        listaHashSetInteger.add(10);
        listaHashSetInteger.add(4);
        listaHashSetInteger.add(7);
        listaHashSetInteger.add(2);
        for (int candidato: listaHashSetInteger){
            System.out.println(candidato); // Como é mostrado, com Integer, ele ordena do menor para o maior
        }

        System.out.println("******** - TreeSet - ********");
        SortedSet<String> listaTreeSet  = new TreeSet<>();
        listaTreeSet.add("Ana");
        listaTreeSet.add("Carlos");
        listaTreeSet.add("Luca");
        listaTreeSet.add("Pedro");
        for (String candidato: listaTreeSet){
            System.out.println(candidato); // O TreeSet respeita a ordem de inserção
        }

    }

}
