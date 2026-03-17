import java.util.Scanner;

public class Triangulo {
    public static void main(String[] args) {
        double lado1,lado2,lado3;
        Scanner sc= new Scanner(System.in);
        System.out.println("Digite el lado 1");
        lado1=sc.nextDouble();
        System.out.println("Digite el lado 2");
        lado2=sc.nextDouble();
        System.out.println("Digite el lado 3");
        lado3=sc.nextDouble();
        sc.close();

        //determinar si es un triagulo valido

        if (lado1+lado2>lado3 && lado1+lado3>lado2 && lado2+lado3>lado1) {
              //determinar si es equilatero
              if (lado1==lado2 && lado1==lado3 ) {
                  System.out.println("El triangulo es equilatero");
              }else if(lado1 !=lado2 && lado1 !=lado3 && lado2!=lado3){  //determinar si es escaleno                      
                   System.out.println("El triangulo es escaleno");
              }else{  
                 System.out.println("El triangulo es isoceles");
              }
        }else{
            System.out.println("Los lados digitados no pueden formar un triangulo");
        }
        
    }
}
