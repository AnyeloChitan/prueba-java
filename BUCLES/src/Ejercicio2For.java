import java.util.Scanner;

public class Ejercicio2For {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Este programa muestra los numeros pares entre 2 y el numero indicado por el usuario");
        
        System.out.println("digite un numero entero positivo");
        int numero= sc.nextInt();

        System.out.println("los numero pares entre 2 y "+ numero+ " son :");

        for(int i=2;i<=numero;i=i+2){
            System.out.print(i +" ");
        }
    }
}
