package Java8.lambda;

interface Figura2 {
    void desenha();
}


public class Exemplo1 {

    public static void main(String[] args) {

        Figura2 fig1 = new Figura2() {
            @Override
            public void desenha() {
                System.out.println("Desenha figura 1");
            }
        };
        fig1.desenha();

        Figura2 fig2 = () -> System.out.println("Desenha figura 2");
        fig2.desenha();

    }
}
