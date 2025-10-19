package Java8.collections;

import java.util.ArrayDeque;
import java.util.Deque;

public class Pilha {

    public static void main(String[] args) {

//        Stack
//          - Implementa pilha (Stack)
//          - Last In/First Out (LIFO). Lembre-se do exemplo da pilha de pratos

        Deque<String> livros = new ArrayDeque<>();
        livros.add("O Pequeno Príncipe");
        livros.add("Dom Quixote");
        livros.add("O Hobbit");

        System.out.println(livros.peek());    //ele mostra o primeiro elemento da fila, mas não remove ele da fila, porém quando não tem mais nada na fila, retorna null
        System.out.println(livros.element()); //faz o mesmo que .peek(), porém quando não tem mais nada na fila, estoura uma exception

        System.out.println(livros.poll()); //ele mostra o primeiro elemento da fila, e já remove ele da fila. E quando não tiver mais nada, retorna null
        System.out.println(livros.remove()); //ele mostra o primeiro elemento da fila, e já remove ele da fila. E quando não tiver mais nada, estoura uma Exception
        // PS: É possível remover também com .pop(). Só que é o mesmo que o .remove()

//        livros.size();       // Mostra o tamanho da pilha
//        livros.clear();      // Limpa a pilha
//        livros.isEmpty();    // Verifica se esta vazia
//        livros.contains(""); // Verifica se contem um elemento em específico


    }

}
