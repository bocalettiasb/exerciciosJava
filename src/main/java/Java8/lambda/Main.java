package Java8.lambda;

import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<Cliente> clienteList = new ArrayList<>();
        clienteList.add(new Cliente("Roberto", 30));
        clienteList.add(new Cliente("Pedro", 20));
        clienteList.add(new Cliente("Carlos", 40));
        clienteList.add(new Cliente("Arthur", 10));
        clienteList.add(new Cliente("Francisco", 20));
        clienteList.add(new Cliente("Marcos", 15));
        clienteList.add(new Cliente("Paulo", 70));
        clienteList.add(new Cliente("Gustavo", 18));

//        for (Cliente c : clienteList){
//            print(c.getNome());
//        }

        clienteList.forEach(c -> print(c.getNome()));
    }

    private static void print(String s){
        System.out.println(s);
    }



}
