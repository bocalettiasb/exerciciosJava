package Java8.collections;

import java.util.ArrayList;
import java.util.List;

public class Lista {

    public static void main(String[] args) {

        List<Usuario> usuarios = new ArrayList<>();

        usuarios.add(new Usuario("Ana"));
        usuarios.add(new Usuario("Carlos"));
        usuarios.add(new Usuario("Lia"));
        usuarios.add(new Usuario("Bia"));
        usuarios.add(new Usuario("Manu"));

        System.out.println("Mostrando a lista de usuários incluídos");
        for (Usuario u: usuarios){
            System.out.println(u);
        }

        System.out.println(usuarios.get(3).nome); //  Pegando a posição da lista

        // Removendo da lista pelo indice
        usuarios.remove(1);

        System.out.println("Mostrando a lista de usuários Atualizada após a remoção por índice");
        for (Usuario u: usuarios){
            System.out.println(u);
        }

        // Removendo da lista pelo objeto
        usuarios.remove(new Usuario("Manu"));

        System.out.println("Mostrando a lista de usuários Atualizada após a remoção por objeto");
        for (Usuario u: usuarios){
            System.out.println(u);
        }

        // Verificando se tem o item na lista
        System.out.println("Tem? " + usuarios.contains(new Usuario("Lia"))); // returna true se tiver. Senão, false.
        // Nota: esta verificação só foi possível, por conta do método hashCode() implementado na classe Usuario.
        // Garantindo a unicidade do elemento;

    }

}
