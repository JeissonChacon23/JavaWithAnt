import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.stream.Collectors;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //Forma tradicional
        /*
        for (Integer numero : Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10)) {
            System.out.println(numero + "");
        }
         */


        //Imprimir una lista usando empresiones Lambda
        //Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10).forEach(n -> System.out.println(n+1 + ""));
        //Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10).forEach(System.out::println);


       /*
        ArrayList<Integer> menorLista = new ArrayList<>();
        //filtrar los números mayores que cinco y agregarlos a la lista menor

        //Programación tradional
        for (Integer numero: Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10)) {
            if(numero > 5){
                menorLista.add(numero);
            }
        }
        for(Integer valor: menorLista){
            System.out.println(valor);
        }


        ArrayList<Integer> mayores = (ArrayList<Integer>) Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10)
        .stream()
                //filtro para hallar los número mayores que 5
                .filter(x -> x > 5)
                //Pone los elementos que se filtraron dentro de una nueva lista, adentro usamos una operación lambda
                //.collect(Collectors.toCollection(() -> new ArrayList<Integer>()));
                        .collect(Collectors.toList());
        mayores.forEach(e -> System.out.println(e));

        */
        //Programación funcional
        System.out.println("Hello World!");

    }


















}
