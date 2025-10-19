package Java8.reflexao;

import java.lang.reflect.Method;
import java.lang.reflect.Parameter;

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

public class ReflexaoExemplo {

    public static void main(String[] args) {

        //TODO ver mais exemplos de reflections
        //Instância da classe produto
        Produto produto = new Produto("Geladeira", 3000.00);

        //Instância da classe Class
        Class cl = produto.getClass();

        //Todos os métodos declarados na classe Produtos
        Method[] method = cl.getDeclaredMethods();

        for (Method m : method){
            System.out.println(m.getName());

            Parameter[] parameters = m.getParameters();
            for (Parameter pr : parameters){

                System.out.println(pr);

            }
        }

    }

}
