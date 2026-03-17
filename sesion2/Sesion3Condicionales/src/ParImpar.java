import java.util.Scanner;

public class ParImpar {
  public static void main(String[] args) {
    int numero;
    Scanner sc= new Scanner(System.in);
    //
    System.out.println("Digite un numero entero");
    numero=sc.nextInt();
    //condicion
    if(numero % 2==0){
        System.out.println("el numero " +numero+" es par");
    }else{
        System.out.println("el numero "+numero+" esimpar");
    }
    sc.close();
  }
}
