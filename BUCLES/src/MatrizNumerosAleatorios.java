import java.util.Scanner;

public class MatrizNumerosAleatorios {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int filas , colunmas;
        int aleatorio;
      
        System.out.println("Este programa imprime un matriz de numeros Aleatorios");

        System.out.println("Digite el numero de filas de la matriz ");
        filas = sc.nextInt();

        System.out.println("Digite el numero de columnas");
        colunmas=sc.nextInt();

        sc.close();
            
       
        System.out.println();
        for(int i=1;i<=filas;i++){

          for(int j=1;j<=colunmas;j++){
            aleatorio=(int)(Math.random()*100 +1);    
            System.out.print(aleatorio+" ");

          }
          System.out.println();
        }


    }
}
