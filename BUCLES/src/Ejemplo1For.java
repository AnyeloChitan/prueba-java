import java.util.Scanner;

public class Ejemplo1For {
    public static void main(String[] args) {

        //implementacion con for de tabla de multiplicar

        Scanner sc= new Scanner(System.in);
        System.out.println("Digite el numero de la tabla de multiplicar");
        int numero=sc.nextInt();
        
        for(int i=1;i<=10;i++){
            System.out.println(numero+" x "+i+" = "+numero*i);
        }
        sc.close();
    }
}
