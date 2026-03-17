import java.util.Scanner;

public class NumerosPares {
    public static void main(String[] args) {
        
       int numero=0; 
       int numerosPares=2;
       Scanner sc=new Scanner(System.in);

      // 1. solicitar numero entero positivo al usuario
        System.out.println("Digite un numero entero positivo");
        numero=sc.nextInt();

        System.out.println("Los numeros pares entre 2 y "+ numero+ " son:");
       while(numerosPares<=numero){

       
        System.out.print(numerosPares+"  ");
        numerosPares=numerosPares+2;
       }

    }
}
