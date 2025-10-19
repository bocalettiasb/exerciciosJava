package Streams;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;


public class Exercicio1 {

    public static void main(String[] args) {

        record Transacao(String cliente, double valor, String categoria) {
        }

        List<Transacao> transacoes = List.of(
                new Transacao("João", 100.0, "Alimentação"),
                new Transacao("Maria", 250.0, "Transporte"),
                new Transacao("João", 300.0, "Transporte"),
                new Transacao("Ana", 50.0, "Alimentação"),
                new Transacao("Maria", 400.0, "Alimentação"),
                new Transacao("Ana", 1000.0, "Viagem"),
                new Transacao("João", 1200.0, "Viagem")
        );

        // 1 - Agrupe as transações por cliente.
        Map<String, List<Transacao>> agrupandoPorCliente = transacoes.stream()
                .collect(Collectors.groupingBy(Transacao::cliente));
        System.out.println("Agrupando por Cliente: " + agrupandoPorCliente);

        // 2 - Para cada cliente, calcule a soma dos valores.
        Map<String, Double> totalPorCliente = transacoes.stream()
                .collect(Collectors.groupingBy(
                        Transacao::cliente,
                        Collectors.summingDouble(Transacao::valor)
                ));
        System.out.println("Soma de valores agrupando por clientes: " + totalPorCliente);

        // 3 - Filtre para mostrar apenas os clientes que gastaram mais de R$ 1000,00 no total.
        Map<String, Double> clientesComGastoAlto = totalPorCliente.entrySet().stream()
                .filter(entry -> entry.getValue() > 1000)
                .sorted(Map.Entry.<String, Double>comparingByValue().reversed())
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (e1, e2) -> e1,
                        LinkedHashMap::new // manter ordem
                ));
        System.out.println("Clientes que gastaram mais de R$1000: " + clientesComGastoAlto);

        // 4 - Ordene os resultados pela soma total (do maior para o menor)
        clientesComGastoAlto.forEach((cliente, total) ->
                System.out.println(cliente + ": R$ " + total)
        );

        // Juntando tudo
        Map<String, Double> totalPorClienteTudo = transacoes.stream()
                .collect(Collectors.groupingBy(
                        Transacao::cliente,
                        Collectors.summingDouble(Transacao::valor)
                ));

        Map<String, Double> clientesComGastoAltoTudo = totalPorClienteTudo.entrySet().stream()
                .filter(entry -> entry.getValue() > 1000)
                .sorted(Map.Entry.<String, Double>comparingByValue().reversed())
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (e1, e2) -> e1,
                        LinkedHashMap::new
                ));

        clientesComGastoAltoTudo.forEach((cliente, total) ->
                System.out.println(cliente + ": R$ " + total)
        );
    }

}
