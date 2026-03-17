import java.util.Scanner;

public class Ejercicio1 {
   public static void main(String[] args) {
    //Declarar variables
    double pesoUsuario, resultado;
    String opcion;
    Scanner sc= new Scanner(System.in);

    System.out.println("Este programa permite calcular tu peso en otro planeta");

    System.out.printf("Elije una de las siguentes lugares: \n Luna \n Marte \n Vegeta \n salir\n  ");

    opcion=sc.nextLine().toLowerCase().trim();

    System.out.println("Digite su peso en kg");

    pesoUsuario=sc.nextInt();
    
    //cerrar scaner
    sc.close();

    //condiones
    if(opcion.equals("salir")){
      System.out.println(" Gracias por usar este programa");
      return;
    }else if(opcion.equals("luna")){
       resultado=pesoUsuario*0.16;
    }else if (opcion.equals("marte")){
      resultado=pesoUsuario*0.38;
    }else if (opcion.equals("vegeta")){
      resultado=pesoUsuario*10;
    }else{
      System.out.println("Elige una opcion valida");
      return;
    }
 
    System.out.println("su peso en: " + opcion+" es "+resultado);
    
   } 
}
