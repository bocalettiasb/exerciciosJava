package Java8.methodReferences;

interface Fig2D{
    void desenha();
}

class Fig2DContrete{
    public static void desenha(){
        System.out.println("Desenha figura por method reference");
    }
}

public class Exemplo03 {

    public static void main(String[] args) {

        //Classe anônima
        Fig2D fig1 = new Fig2D() {
            @Override
            public void desenha() {
                System.out.println("Desenha figura por classe anônima");
            }
        };
        fig1.desenha();

        //Lambda expression
        Fig2D fig2 = () -> System.out.println("Desenha figura por lambda expression");
        fig2.desenha();

        //Method reference
        Fig2D fig3 = Fig2DContrete::desenha;
        fig3.desenha();

    }

}
