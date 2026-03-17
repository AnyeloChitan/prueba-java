import java.util.Scanner;

public class CirculoCalculos {

    public static double capturarRadio(Scanner sc, int max,int min){
        double radio;
     while(true){
      System.out.println("Digite el radio del circulo");
      radio=sc.nextDouble();
      if(radio<=min && radio>=0){
        System.out.println("El radio debe ser mayor que cero ");
      } else{
        break;
      }
     }
     return radio;

    }

    public static double calcularDiametro(double radio){
        double resultado;
        resultado=2*radio;
        return resultado;
    }

    public static double calcularArea(double radio){
        
        return  radio*radio*Math.PI;
    }
    public static double calcularPerimetro(double radio){
        
        return  2*radio*Math.PI;
    }

    
}
