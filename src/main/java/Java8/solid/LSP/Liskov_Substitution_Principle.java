package Java8.solid.LSP;

public class Liskov_Substitution_Principle {

// (LSP) – Princípio da Substituição de Liskov

/*
O Princípio da Substituição de Liskov, proposto por Barbara Liskov, afirma que “objetos de uma classe derivada devem poder substituir objetos de sua classe base
sem alterar as propriedades desejáveis do programa”.
Em outras palavras, se S é uma subclasse de T, então os objetos de T podem ser substituídos por objetos de S sem que o comportamento correto do programa seja alterado.

####### - Implementando o LSP - #######
 Para implementar o LSP, é importante garantir que a subclasse mantenha o comportamento da classe base. Isso inclui:

* Preservar a assinatura dos métodos: A subclasse deve implementar todos os métodos da classe base com a mesma assinatura.
* Manter as invariantes: A subclasse não deve violar nenhuma condição invariável da classe base.
* Garantir a pós-condição: A subclasse não deve enfraquecer as pós-condições dos métodos da classe base.
* Respeitar a pré-condição: A subclasse não deve fortalecer as pré-condições dos métodos da classe base.

 */

// Exemplo de violação do LSP
//public class Retangulo {
//    protected int largura;
//    protected int altura;
//
//    public void setLargura(int largura) {
//        this.largura = largura;
//    }
//
//    public void setAltura(int altura) {
//        this.altura = altura;
//    }
//
//    public int getArea() {
//        return largura * altura;
//    }
//}
//public class Quadrado extends Retangulo {
//    @Override
//    public void setLargura(int largura) {
//        this.largura = largura;
//        this.altura = largura; // Quadrado deve ter todos os lados iguais
//    }
//
//    @Override
//    public void setAltura(int altura) {
//        this.altura = altura;
//        this.largura = altura; // Quadrado deve ter todos os lados iguais
//    }
//}
//public class Main {
//    public static void main(String[] args) {
//        Retangulo retangulo = new Quadrado();
//        retangulo.setLargura(5);
//        retangulo.setAltura(10);
//
//        // Espera-se que a área seja 50 (5 * 10), mas será 100 (10 * 10)
//        System.out.println("Área: " + retangulo.getArea());
//    }
//}

// Aplicando o LSP corretamente
    public interface Forma {
        int getArea();
    }
    public static class Retangulo implements Forma {
        private int largura;
        private int altura;

        public Retangulo(int largura, int altura) {
            this.largura = largura;
            this.altura = altura;
        }

        public void setLargura(int largura) {
            this.largura = largura;
        }

        public void setAltura(int altura) {
            this.altura = altura;
        }

        @Override
        public int getArea() {
            return largura * altura;
        }
    }

    public static class Quadrado implements Forma {
        private int lado;

        public Quadrado(int lado) {
            this.lado = lado;
        }

        public void setLado(int lado) {
            this.lado = lado;
        }

        @Override
        public int getArea() {
            return lado * lado;
        }
    }
    public static void main(String[] args) {
        Forma retangulo = new Retangulo(5, 10);
        System.out.println("Área do retângulo: " + retangulo.getArea());

        Forma quadrado = new Quadrado(10);
        System.out.println("Área do quadrado: " + quadrado.getArea());
    }

}
