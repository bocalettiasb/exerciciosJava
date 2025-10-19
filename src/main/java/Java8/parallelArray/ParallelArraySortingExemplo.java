package Java8.parallelArray;

import java.util.Arrays;

public class ParallelArraySortingExemplo {

    public static void main(String[] args) {

        int[] meu_array = {5,8,1,0,6,9,50,-3};

        for(int i: meu_array){
            System.out.print(i + " ");
        }

        //A função parallelSort() da classe Arrays faz uso de threading para realizar a ordenação dos elementos do array paralelamente.
        //Contudo, o overhead da paralelização faz com que nem sempre seja rápido suficiente como o antigo método Arrays.sort().
        //Principalmente quando se trata de arrays com poucos elementos.
        Arrays.parallelSort(meu_array);
        System.out.println();

        for(int i: meu_array){
            System.out.print(i + " ");
        }

    }

}
