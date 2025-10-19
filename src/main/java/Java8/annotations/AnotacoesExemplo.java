package Java8.annotations;

import java.lang.annotation.Repeatable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

//Assim que é criada a annotation
@Repeatable(Voltagens.class) //Isso mostra que podem ter annotations repetidas
@interface Voltagem{
    String tensao();
}

@Retention(RetentionPolicy.RUNTIME) //Isso é obrigatório. Que é para informar ao compilador que estará disponível durante todo o tempo de execução da JVM
@interface Voltagens{
    Voltagem[] value();
}
@Voltagem(tensao = "110")
@Voltagem(tensao = "220")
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

public class AnotacoesExemplo {

    // @Override = Pra sobreescerver um método
    // Deprecated = Utilizado pra informar que um método foi descontinuado
    // SuppressWarnings = Utilizado para que o pré compilador ignore qualquer possível warning contido no código


    public static void main(String[] args) {

        Voltagem[] volts = Produto.class.getAnnotationsByType(Voltagem.class);

        for (Voltagem v : volts){
            System.out.println(v.tensao());
        }

    }

}
