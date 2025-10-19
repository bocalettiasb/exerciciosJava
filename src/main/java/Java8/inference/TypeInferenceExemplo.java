package Java8.inference;

import java.util.ArrayList;
import java.util.List;

class Produto {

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
}

class ImprimeProdutos {
    public static void imprime(List<Produto> lista){
        if(!lista.isEmpty()){
            lista.forEach(produto -> System.out.println(produto.getNome()));
        } else {
            System.out.println("Lista vazia");
        }
    }
}

public class TypeInferenceExemplo {

    public static void main(String[] args) {

        //TODO ver mais exemplos de inferencia de tipos

        List<Produto> listaProduto = new ArrayList<Produto>();
        listaProduto.add(new Produto("TV 42'",2000.00));
        listaProduto.add(new Produto("Geladeira 470L",3200.00));
        listaProduto.add(new Produto("Fogão 4 bocas",900.00));
        listaProduto.add(new Produto("Videogame",1999.00));
        listaProduto.add(new Produto("Microondas",550.00));
        listaProduto.add(new Produto("Geladeira 120L",900.00));

        ImprimeProdutos.imprime(new ArrayList<>());
        ImprimeProdutos.imprime(listaProduto);

    }

}
