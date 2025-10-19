package Java8.collections;

import java.util.LinkedList;
import java.util.Queue;

public class Fila {

    public static void main(String[] args) {

//        Queue
//            - Implementa fila
//            - First In/First Out(FIFO)

        Queue<String> fila = new LinkedList<>();
        fila.add("Ana");        // lançará uma exceção caso a fila esteja cheia.
        fila.offer("Bia");   // retorna falso caso a fila esteja cheia.
//        fila.add("Carlos");
//        fila.offer("Daniel");
//        fila.add("Rafaela");
//        fila.offer("Gui");

        System.out.println(fila.peek()); //ele mostra o primeiro elemento da fila, mas não remove ele da fila, porém quando não tem mais nada na fila, retorna null
        System.out.println(fila.peek());
        System.out.println(fila.element()); //faz o mesmo que .peek(), porém quando não tem mais nada na fila, estoura uma exception

        System.out.println(fila.poll()); //ele mostra o primeiro elemento da fila, e já remove ele da fila. E quando não tiver mais nada, retorna null
        System.out.println(fila.remove()); //ele mostra o primeiro elemento da fila, e já remove ele da fila. E quando não tiver mais nada, estoura uma Exception

//        fila.size();       // Mostra o tamanho da fila
//        fila.clear();      // Limpa a fila
//        fila.isEmpty();    // Verifica se esta vazia
//        fila.contains(""); // Verifica se contem um elemento em específico

    }

}
