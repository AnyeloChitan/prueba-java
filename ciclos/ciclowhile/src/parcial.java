import java.util.Scanner;

public class parcial {
    public static void main(String[] args) {
        //Definir variables
        Scanner sc =new Scanner(System.in);
        int[] numeros =new int[8];
        int suma=0,mayorAlPromerio=0;
        double promedio;
        
        //Cargar el array con numeros entre 20 y 80
        for(int i=0;i<numeros.length;i++){
            System.out.println("Digite un numero entero entre 20y 80");
            numeros[i]=sc.nextInt();
            while(numeros[i]<20||numeros[i]>80){
                System.out.println("El numero debe estar entre 20 y 80");
                numeros[i]=sc.nextInt();
            }
        }
        sc.close();

        //Calcular el promedio de los numeros de array

        for(int i=0;i<numeros.length;i++){
          suma=suma+numeros[i];
        }
        promedio= (double) suma/numeros.length;
        System.out.println("El promedio es: "+promedio);
        // Contar cuantos numeros son mayores que el promedio

        for(int i=0;i<numeros.length;i++){
          if (numeros[i]>promedio){
           System.out.println("numeros["+i+"] = "+numeros[i]+" es mayor al promedio :"+promedio);
           mayorAlPromerio ++;
          }  
        }
        System.out.println("la cantidad de numeros mayores al promedio es: "+mayorAlPromerio);
    }
}
