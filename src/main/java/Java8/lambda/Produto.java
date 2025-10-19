package Java8.lambda;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Produto {

    private String nome;
    private Double preco;

    public Produto(String nome, Double preco) {
        this.nome = nome;
        this.preco = preco;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Double getPreco() {
        return preco;
    }

    public void setPreco(Double preco) {
        this.preco = preco;
    }

    public static void main(String[] args) {

        List<Produto> listaProduto = new ArrayList<Produto>();
        listaProduto.add(new Produto("TV 42'",2000.00));
        listaProduto.add(new Produto("Geladeira 470L",3200.00));
        listaProduto.add(new Produto("Fogão 4 bocas",900.00));
        listaProduto.add(new Produto("Videogame",1999.00));
        listaProduto.add(new Produto("Microondas",550.00));
        listaProduto.add(new Produto("Geladeira 120L",900.00));

        //Lambda expression com argumento
        System.out.println("Forma desordenada");
        listaProduto.forEach((p) -> System.out.println(p.nome + " = " + p.preco)); //Forma desordenada

        System.out.println("\n ########################################################\n");

        System.out.println("Forma ordenada");
//        listaProduto.sort((p1,p2) -> p1.getPreco().compareTo(p2.getPreco())); //Jeito 1 de ordenar a lista
        listaProduto.sort(Comparator.comparing(Produto::getPreco));           //Jeito 2 de ordenar a lista
        listaProduto.forEach((p) -> System.out.println(p.nome + " = " + p.preco));

        System.out.println("\n ########################################################\n");

        listaProduto.forEach((p) -> {
            System.out.println(p.nome);
            System.out.println(p.preco);
        });

        System.out.println("\n ########################### - Usando Stream - #############################\n");
        listaProduto.stream()
                .filter( produto -> produto.getNome().contains("Geladeira")) //Filtrando por geladeiras
                .sorted(Comparator.comparing(Produto::getPreco)) // Ordenando por preço (de forma crescente)
//                .sorted((produto1, produto2) -> produto1.getPreco().compareTo(produto2.getPreco())) // Outra forma de ordenar por preço
                .map(produto -> produto.getNome().toUpperCase()) //Obtendo apenas os nomes
                .forEach(System.out::println); //Mostrando os resultados usando lambda


    }


}
