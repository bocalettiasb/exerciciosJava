package Java8.methodReferences;


//Anotações
//                   Tipo                      |      Lambda Expression Syntax     | Method Reference Syntax |
//                         Método de instância | (arg) -> instância.método(arg)    | instância::método       |
//                             Método estático | arg-> Classe.método_estático(arg) | Classe::método_estático |
// Método de instância de um objeto arbitrário | obj -> obj.metodo()               | Classe::método          |
//                             A um construtor | () -> new Classe()                | Classe::new             |

// TODO ver mais exemplos de method references
interface Figura2DOutro{
    RetanguloOutro desenha(Double largura, Double altura);

}

class RetanguloOutro{
    public RetanguloOutro(Double largura, Double altura){
        System.out.println("Desenha retângulo de Largura: " +largura+ " e Altura: " +altura);
    }
}

public class   Exemplo01ComConstrutor {

    public static void main(String[] args) {

        Figura2DOutro figura2DOutro = RetanguloOutro::new;
        figura2DOutro.desenha(10.0, 2.5);

    }

}
