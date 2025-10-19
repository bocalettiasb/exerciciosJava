package Java8.stream;

import java.math.BigDecimal;
import java.util.*;

public class StreamAvancados {

    public static void main(String[] args) {

        List<Funcionario> funcionarios = Arrays.asList(
                new Funcionario("José", 32, new BigDecimal("4500"), Arrays.asList("música", "futebol")),
                new Funcionario("Luana", 23, new BigDecimal("2800"), Arrays.asList("teatro", "academia")),
                new Funcionario("Paulo", 19, new BigDecimal("1300"), Arrays.asList("videogame", "leitura")),
                new Funcionario("Guilherme", 28, new BigDecimal("5300"), Arrays.asList("música", "pescar")),
                new Funcionario("Karina", 32, new BigDecimal("4500"), Arrays.asList("surfar", "futebol")),
                new Funcionario("Ana", 19, new BigDecimal("1300"), Arrays.asList("leitura", "arte")));

//        Map<Integer, List<BigDecimal>> salariosPorIdade = funcionarios.stream()
//                .collect(Collectors.groupingBy(Funcionario::getIdade, Collectors.mapping(Funcionario::getSalario, Collectors.toList())));
//        System.out.println(salariosPorIdade);

//        Map<Integer, List<Funcionario>> agrupandoPorIdade =
//                funcionarios.stream()
//                        .collect(Collectors.groupingBy(Funcionario::getIdade));
//        System.out.println(agrupandoPorIdade);

        //Mapa ou dicionario de dados
//        funcionarios.stream()
//                .collect(Collectors.toMap(Funcionario::getNome, Funcionario::getHobbies))
//                .forEach((key, value) -> System.out.println(key + " => " + value));
//        System.out.println(hobbiesPorNomeMap);


        // Usando o flatmap. Ele é um "achatamento" de valores. No exemplo, ele vai juntar tudo em uma lista só
        //NOTA: CONTÉM REPETIÇÕES. Caso queira remover, use distinct() ou toSet()
//        List<String> hobbiesGerais = funcionarios.stream()
//                .flatMap(funcionario -> funcionario.getHobbies().stream())
//                .collect(Collectors.toList());
//        System.out.println(hobbiesGerais);

//        BigDecimal valorInicial = BigDecimal.ZERO;
        //Assim é só caso precise debuggar pra ver os valores certinhos
//        BinaryOperator<BigDecimal> acumulador = (x,y) -> {
//            System.out.println(x + " => "  + y);
//            return x.add(y);
//        };
//        BinaryOperator<BigDecimal> acumulador = (x,y) -> x.add(y);
//        BigDecimal somaTodosSalarios =
//                funcionarios.stream()
//                    .map(Funcionario::getSalario)
//                        .reduce(valorInicial, acumulador);
//        System.out.println(somaTodosSalarios);


    }


}
