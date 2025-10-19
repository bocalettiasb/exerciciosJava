package Java8.collections;

import java.util.*;

public class NomesENumerosOrdenados {

    public static void main(String[] args) {

//        //Ordenando nomes
//        String[] nomes = new String[]{"João", "Gustavo", "Maria", "José", "Ana"};
//
//        System.out.println("Nomes não ordenados:");
//        for(String nome : nomes)
//            System.out.println(nome);
//        System.out.println();
//
//        Arrays.sort(nomes);
//
//        System.out.println("Nomes ordenados:");
//        for(String nome : nomes)
//            System.out.println(nome);
//        System.out.println();
//
//        //Ordenando números
//        int[] numeros = new int[]{20,2, 8, 19, 100, 5, 1, 6, 13};
//
//        System.out.println("Números não ordenados:");
//        for(int numero : numeros)
//            System.out.println(numero);
//        System.out.println();
//
//        Arrays.sort(numeros);
//
//        System.out.println("Números ordenados:");
//        for(int numero : numeros)
//            System.out.println(numero);
//        System.out.println();

        List<Integer> testeList = new ArrayList<>();
        testeList.add(10);
        testeList.add(5);
        testeList.add(8);

        Collections.sort(testeList);
        int i= 0;
        System.out.println(i);
        System.out.println(++i);
        System.out.println(i); 

    }
}
