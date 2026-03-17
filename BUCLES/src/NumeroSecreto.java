// Indentificacion de actividades 
//  1. generar un numero aleatorio entre uno y 100
//  2. repetir 3 y 4 hasta que el usuario adivine
//  3. solicitar un nujmero entre 1-100 al usurio
//  4. indicar al usurio si el numero ingresado es mayor o menor al numero secreto
//  5. indicar el numero de intentos y el mensaje "Felicitaciones ganaste"

import java.util.Scanner;

public class NumeroSecreto {
    public static void main(String[] args) {
        int numero=0;
        int intentos=0;
        boolean salir=false;
        Scanner sc=new Scanner(System.in);
       //1. generar un numero aleatorio entre uno y 100
       // 
       int numeroSecreto=(int) (Math.random()*100  + 1);

       System.out.println("Adivina el numero secreto");
       //2. repetir 3 y 4 hasta que el usuario adivine

        while(numero!=numeroSecreto){
          //  3. solicitar un numero entre 1-100 al usurio
           System.out.println("Digita un numero entre 1 y 100 , digite 0 para salir");
            numero=sc.nextInt();
            intentos++;

            // opocion salir
           if(numero==0){
            salir=true;
            break;
           }
          //  4. indicar al usuario si el numero ingresado es mayor o menor al numero secreto
           if(numero>numeroSecreto){
            System.out.println("numero ingresado es mayor ");
           }
           if(numero<numeroSecreto){
            System.out.println("numero ingresado es menor ");
           }
         


        }
        sc.close();

       //  5. indicar el numero de intentos y el mensaje "Felicitaciones ganaste"
       if(salir){
        System.out.println("Elegiste la opcion salir, gracias por usar nujestro programa");
       }else{
       System.out.println("Felicitaciones Ganaste con "+ intentos+ " intentos");
       }

    }
}
