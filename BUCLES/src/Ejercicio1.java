//         EJERCICIO 1:
// Escribe un programa que le pida al usuario que ingrese números enteros. El programa debe seguir solicitando números hasta que el usuario ingrese un número negativo. 
// Al final, el programa debe imprimir la suma total de todos los números positivos ingresados.

import java.util.Scanner;

public class Ejercicio1 {
    public static void main(String[] args) {

        //Entradas: numero entero ingreasado por usuario
        //Salidas: suma de los numeros positivos ingresados
     Scanner sc=new Scanner(System.in);
     int numero=0;
     int suma=0;

      while(numero>=0){
        
        suma=suma+numero;
        System.out.println("Digite un numero entero");
        numero=sc.nextInt();    
          
        }

     sc.close();
     System.out.println("la sumas es : "+suma);
        
    }
}
