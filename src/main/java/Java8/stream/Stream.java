package Java8.stream;

import Java8.lambda.Cliente;

import java.util.*;

public class Stream {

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

        //Retorna qualquer funcionario
//        clienteList.stream()
//                .map(Cliente::getNome)
//                .findAny()
//                .ifPresent(System.out::println);

        //Abaixo mostra como fazer uma lista sem repetir valores. No caso, usando o SET.
        // Porém, também poderiamos utilizar o distinct do Stream, que também faz a mesma coisa.
//        Set<Integer> idadesSemRepetir = clienteList.stream().map(Cliente::getIdade).collect(Collectors.toSet());
//        printaListaGenerica(Collections.singletonList(idadesSemRepetir.stream().toList()));

//        clienteList.stream().filter(c -> c.getIdade() < 18); //Retornarão apenas os clientes menores que 18 anos
//        long qtdeMenoresDeIdade = clienteList.stream().filter(c -> c.getIdade() < 18).count();
//        System.out.println("Quantidade de clientes menores de idade: " + qtdeMenoresDeIdade);

//        List<Cliente> clienteMenoresIdade = clienteList.stream().filter(c -> c.getIdade() < 18).collect(Collectors.toList()); //Caso queira transformar novamente em lista
//        printaListaCliente(clienteMenoresIdade);

//        List<Integer> clienteMap =
//                clienteList.stream()
//                    .map(c -> c.getIdade()) //Usando o map para transformar a lista de cliente p/ integer usando a idade como chave
//                    .filter( i -> i < 18).collect(Collectors.toList()); //também filtrando a idade menor de 18 anos
//        printaListaGenerica(Collections.singletonList(clienteMap));

//        List<String> clienteMapString =
//                clienteList.stream()
//                        .map(c -> c.getNome()).collect(Collectors.toList()); // Por conta do GetNome, o map foi transformado em uma lista de strings
//        printaListaGenerica(Collections.singletonList(clienteMapString));


    }

    private static void printaListaCliente(List<Cliente> clienteList){
        clienteList.forEach(c -> print(c.getNome()));
    }

    private static void printaListaGenerica(List<Object> objectList){
        objectList.forEach(c -> print(c.toString()));
    }
    private static void print(String s){
        System.out.println(s);
    }
}
