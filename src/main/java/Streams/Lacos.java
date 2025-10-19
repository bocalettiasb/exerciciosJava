package Streams;

import java.util.Iterator;
import java.util.List;
import java.util.stream.IntStream;

public class Lacos {

    public static void main(String[] args) {

        List<String> lista = List.of("A", "B", "C", "D");

        for (int i = 0; i < lista.size(); i++) {
            String item = lista.get(i);
            if (i == 0) {
                // Tratamento especial para o primeiro
                System.out.println("Primeiro item: " + item);
            } else {
                // Tratamento para os demais
                System.out.println("Outro item: " + item);
            }
        }

        Iterator<String> iterator = lista.iterator();

        if (iterator.hasNext()) {
            String primeiro = iterator.next();
            // Tratamento do primeiro
            System.out.println("Primeiro item: " + primeiro);
        }

        while (iterator.hasNext()) {
            String item = iterator.next();
            // Tratamento dos demais
            System.out.println("Outro item: " + item);
        }

        IntStream.range(0, lista.size())
                .forEach(i -> {
                    String item = lista.get(i);
                    if (i == 0) {
                        System.out.println("Primeiro: " + item);
                    } else {
                        System.out.println("Outro: " + item);
                    }
                });
    }

}
