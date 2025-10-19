package Java8.lambda;

import java.util.ArrayList;
import java.util.List;

class Produto2{
    private String nome;
    private Double preco;

    public Produto2(String nome, Double preco) {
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
}

public class Exemplo02 {

    public static void main(String[] args) {
        List<Produto> produtoList = new ArrayList<Produto>();
        produtoList.add(new Produto("TV 42'", 2000.00));
        produtoList.add(new Produto("Geladeira 470L", 3200.00));
        produtoList.add(new Produto("Fogão 4 bocas", 900.00));
        produtoList.add(new Produto("Videogame", 1999.00));
        produtoList.add(new Produto("Microondas", 550.00));

        System.out.println("########### - Exemplo utilizando Lambda expression com um argumento - ###########");
        produtoList.forEach( (produto) -> System.out.println(produto.getNome() + " = " + produto.getPreco()));

        System.out.println("########### - Exemplo utilizando Lambda expression com dois argumentos - ###########");
        // Ordenando a lista utilizando o método SORT
        produtoList.sort( (produto1, produto2) -> produto1.getPreco().compareTo(produto2.getPreco()));
        //produtoList.sort(Comparator.comparing(Produto::getPreco)); -> é a mesma coisa que a linha acima, só que mais compacto
        produtoList.forEach( (produto) -> System.out.println(produto.getNome() + " = " + produto.getPreco()));

        System.out.println("########### - Exemplo utilizando Lambda expression com dois argumentos em múltiplos métodos - ###########");
        produtoList.forEach( (produto) -> {
            System.out.println("Nome: "+ produto.getNome());
            System.out.println("Preço: "+ produto.getPreco());
        });
    }

}
