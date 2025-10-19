package Desafios;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class SockMerchant {

//    O problema é direto e nos diz:"Determine quantos pares de meias com cores correspondentes existem."
//    Logo após ele nos dá a sequência:
//
//    n = 7
//    arr = [1,2,1,2,1,3,2]
    // Resposta: 2 (onde arr[1,1] e arr[2,2]


    //Usando Map e loop simples (Java 17)
    public static int sockMerchantMap(int n, List<Integer> ar) {
        Map<Integer, Integer> sockCount = new HashMap<>();

        for (Integer color : ar) {
            sockCount.put(color, sockCount.getOrDefault(color, 0) + 1);
        }
        int pairs = 0;
        for (Integer count : sockCount.values()) {
            pairs += count / 2;
        }

        return pairs;
    }

    //Usando Stream
    public static int sockMerchantStream(List<Integer> ar) {
        return ar.stream()
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .values()
                .stream()
                .mapToInt(count -> (int) (count / 2))
                .sum();
    }

    //Usando array no parametro
    public static int sockMerchantArray(int n, int[] arr) {
        Map<Integer, Integer> countMap = new HashMap<>();
        for (int color : arr)
            countMap.put(color, countMap.getOrDefault(color, 0) + 1);
        int pairs = 0;
        for (int count : countMap.values())
            pairs += count / 2;
        return pairs;
    }

    public static void main(String[] args) {
        List<Integer> socks = List.of(10, 20, 20, 10, 10, 30, 50, 10, 20);
        int[] intArray = socks.stream()
                .mapToInt(Integer::intValue)
                .toArray();
        System.out.println("Total de pares (Map): " + sockMerchantMap(socks.size(), socks)); // 3
        System.out.println("Total de pares (Stream): " + sockMerchantStream(socks)); // 3
        System.out.println("Total de pares (Array): " + sockMerchantArray(socks.size(), intArray)); // 3
    }

//    testando alteração

}
