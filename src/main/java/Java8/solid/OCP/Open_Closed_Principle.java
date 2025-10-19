package Java8.solid.OCP;

// Open/Closed Principle (OCP) – Princípio Aberto/Fechado

/*
    O Princípio Aberto/Fechado afirma que as classes devem ser abertas para extensão, mas fechadas para modificação.
    Isso significa que você deve poder adicionar novas funcionalidades a uma classe existente sem alterar o código dela.
    Esse princípio é fundamental para criar sistemas flexíveis e robustos que podem evoluir com novos requisitos sem introduzir bugs no código existente.
 */


// Exemplo sem OCP
//public class Compra {
//    private double valor;
//    private String tipoDesconto;
//
//    public Compra(double valor, String tipoDesconto) {
//        this.valor = valor;
//        this.tipoDesconto = tipoDesconto;
//    }
//
//    public double calcularDesconto() {
//        if (tipoDesconto.equals("Natal")) {
//            return valor * 0.1; // 10% de desconto
//        } else if (tipoDesconto.equals("AnoNovo")) {
//            return valor * 0.2; // 20% de desconto
//        }
//        return 0;
//    }
//}

// Exemplo aplicando o OCP
public class Open_Closed_Principle {

    public interface Desconto {
        double aplicarDesconto(double valor);
    }

    public static class DescontoNatal implements Desconto {
        @Override
        public double aplicarDesconto(double valor) {
            return valor * 0.1; // 10% de desconto
        }
    }

    public static class DescontoAnoNovo implements Desconto {
        @Override
        public double aplicarDesconto(double valor) {
            return valor * 0.2; // 20% de desconto
        }
    }

    public static class Compra {
        private double valor;
        private Desconto desconto;

        public Compra(double valor, Desconto desconto) {
            this.valor = valor;
            this.desconto = desconto;
        }

        public double calcularDesconto() {
            return desconto.aplicarDesconto(valor);
        }
    }

    public static void main(String[] args) {

        double valor = 50.00;

        Desconto descontoNatal = new DescontoNatal();
        Compra compraNatal = new Compra(valor, descontoNatal);
        System.out.println(compraNatal.calcularDesconto());

        Desconto descontoAnoNovo = new DescontoAnoNovo();
        Compra compraAnoNovo = new Compra(valor, descontoAnoNovo);
        System.out.println(compraAnoNovo.calcularDesconto());

    }

/*
    Como aplicar o OCP em projetos reais?
    Use Interfaces e Abstrações: Defina comportamentos comuns usando interfaces ou classes abstratas.
    Isso permite que novas implementações sejam adicionadas sem alterar o código existente.
    Composição sobre Herança: Prefira compor comportamentos usando interfaces e delegação em vez de criar hierarquias complexas de classes.
    Isso facilita a extensão de funcionalidades.
    Design Patterns: Utilize padrões de projeto como Strategy, Decorator e Factory.
    Esses padrões facilitam a implementação do OCP ao estruturar o código de maneira extensível.
    O Princípio Aberto/Fechado é essencial para desenvolver sistemas que possam crescer e evoluir de maneira sustentável.
    Ao seguir o OCP, você cria código que pode ser estendido sem necessidade de modificações, resultando em um sistema mais estável e fácil de manter.
    A aplicação de padrões de projeto e o uso de abstrações são estratégias chave para implementar este princípio de forma mais organizada.
 */

}
