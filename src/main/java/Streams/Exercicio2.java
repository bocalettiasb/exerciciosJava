package Streams;

import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

public class Exercicio2 {

    public static void main(String[] args) {

        record Produto(String nome, String categoria, BigDecimal preco) {
        }

        List<Produto> produtos = List.of(
                new Produto("Notebook", "Eletrônicos", new BigDecimal("3000")),
                new Produto("Liquidificador", "Casa", new BigDecimal("200")),
                new Produto("Fone", "Eletrônicos", new BigDecimal("300")),
                new Produto("Bicicleta", "Esportes", new BigDecimal("1200")),
                new Produto("Tênis", "Esportes", new BigDecimal("500")),
                new Produto("Celular", "Eletrônicos", new BigDecimal("2500")),
                new Produto("Panela", "Casa", new BigDecimal("150")),
                new Produto("Bola", "Esportes", new BigDecimal("100"))
        );

        System.out.println(" ***** - Desafio 1 - ***** ");
//    1 - Agrupe os produtos por categoria
        Map<String, List<Produto>> produtosPorCategoria = produtos.stream()
                .collect(Collectors.groupingBy(Produto::categoria));
        System.out.println("Produtos por categoria: " + produtosPorCategoria);

//    2 - Para cada categoria, encontre o produto mais caro
//        Map<String, Optional<Double>> maisCaroPorCategoria = produtos.stream()
//                .collect(Collectors.groupingBy(
//                        Produto::categoria,
//                        Collectors.mapping(Produto::preco, Collectors.maxBy(Comparator.naturalOrder()))
//                )); // Outra maneira de fazer

        Map<String, Optional<Produto>> maisCaroPorCategoria = produtos.stream()
                .collect(Collectors.groupingBy(
                        Produto::categoria,
                        Collectors.maxBy(Comparator.comparing(Produto::preco))
                ));
        System.out.println("Maiores produtos por categoria: " + maisCaroPorCategoria);

//    3 - Imprima os resultados no formato: Categoria: Nome (Preço)
        maisCaroPorCategoria.forEach((categoria, produtoOpt) ->
                produtoOpt.ifPresent(produto ->
                        System.out.printf("%s: %s (R$%.2f)%n",
                                categoria, produto.nome(), produto.preco())
                )
        );

        System.out.println(" ***** - Desafio 2 - ***** ");
        //Mostrar o total vendido por vendedor, ordenado do maior para o menor

        record Venda(String vendedor, String produto, BigDecimal valor) {
        }

        List<Venda> vendas = List.of(
                new Venda("João", "Carro", new BigDecimal("100")),
                new Venda("Maria", "Moto", new BigDecimal("50")),
                new Venda("Manuel", "TV", new BigDecimal("75")),
                new Venda("João", "Relogio", new BigDecimal("200")),
                new Venda("Maria", "Computador", new BigDecimal("20")),
                new Venda("Maria", "Fogão", new BigDecimal("10")),
                new Venda("Joana", "Microondas", new BigDecimal("90")),
                new Venda("Manuel", "Caderno", new BigDecimal("150"))
        );

//        Map<String, DoubleSummaryStatistics> totalPorVendedor = vendas.stream()
//                .collect(
//                        Collectors.groupingBy(
//                                Venda::vendedor,
//                                Collectors.summarizingDouble(Venda::valor)
//                        )); // Desta maneira é usada quando o valor é do tipo double

        Map<String, BigDecimal> totalPorVendedor = vendas.stream()
                .collect(Collectors.groupingBy(
                        Venda::vendedor,
                        Collectors.reducing(
                                BigDecimal.ZERO,
                                Venda::valor,
                                BigDecimal::add
                        )
                ));
        System.out.println("Total de vendas por vendedor" + totalPorVendedor);

        // Ordenar do maior para o menor e imprimir
        totalPorVendedor.entrySet().stream()
                .sorted(Map.Entry.<String, BigDecimal>comparingByValue().reversed())
                .forEach(entry ->
                        System.out.printf("%s: R$%.2f%n", entry.getKey(), entry.getValue())
                );

        System.out.println(" ***** - Desafio 3 - ***** ");
        //Dada uma lista de frases, encontre todas as palavras únicas, ignorando maiúsculas/minúsculas.
        List<String> frases = List.of(
                "Java é incrível",
                "Spring Boot é poderoso",
                "java é versátil"
        );

        List<String> nomesUnicosComInicialMaiusculo = frases.stream()
                .flatMap(frase -> Arrays.stream(frase.split("\\s+"))) // quebra as frases em palavras
                .filter(palavra -> Character.isUpperCase(palavra.charAt(0))) // pega só as que começam com maiúscula
                .distinct() // remove duplicadas
                .sorted()   // ordena
                .collect(Collectors.toList());
        System.out.println(nomesUnicosComInicialMaiusculo);

        List<String> palavrasUnicas = frases.stream()
                .flatMap(frase -> Arrays.stream(frase.split("\\s+")))
                .map(p -> p.toLowerCase()) // ou .map(String::toLowerCase)
                .distinct()
                .sorted()
                .collect(Collectors.toList());
        System.out.println(palavrasUnicas);

        // Se quiser manter o formato original (com letras como vieram na frase),
        // mas sem repetições (ignorando diferença entre maiúsculas/minúsculas), dá pra usar um LinkedHashMap:
        List<String> palavrasUnicasPreservandoFormato = frases.stream()
                .flatMap(frase -> Arrays.stream(frase.split("\\s+")))
                .collect(Collectors.toMap(
                        palavra -> palavra.toLowerCase(), // chave: minúscula
                        palavra -> palavra,               // valor: original
                        (existente, novo) -> existente,   // resolve duplicatas
                        LinkedHashMap::new                // mantém ordem
                ))
                .values().stream().toList();
        System.out.println(palavrasUnicasPreservandoFormato);

        System.out.println(" ***** - Desafio 4 - ***** ");
        // Agrupar os nomes por primeira letra

        List<String> nomes = List.of("Ana", "Amanda", "Carlos", "Camila", "Bruno");

        Map<Character, List<String>> agrupadoPorInicial = nomes.stream()
                .collect(Collectors.groupingBy(
                        nome -> Character.toLowerCase(nome.charAt(0))
                ));
        System.out.println(agrupadoPorInicial);
    }

}
