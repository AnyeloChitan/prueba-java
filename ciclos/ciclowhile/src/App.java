import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);
        int numero=0;
        int suma=0;

        while(numero>=0){

            suma=suma+numero;

            System.out.println("digite un numero(salir con un numero negativo)");
            numero=sc.nextInt();


        }
        System.out.println("la suma de los enteros positivos digitados es :"+suma);

  
    }
}
