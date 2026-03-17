import java.util.Scanner;
public class Array {
    public static void main(String[] args) {
      Scanner sc=new Scanner(System.in);

        int [] numeros =new int[10];   
        int pares=0,impares=0,numero;
     
        
        //Recorrer el array para cargar datos
        for(int i=0;i<numeros.length;i++){
            while(true){
                System.out.println("Digite un numero entero positivo");
                numero=sc.nextInt();
                if(numero<0){
                    System.out.println("el numero deber ser positivo");
                }else{
                    numeros[i]=numero;
                    break;
                }
            }

            }   
         //imprimir el array
         System.out.print("el array numeros es: {");
         for(int i=0;i<numeros.length;i++){         
           System.out.print(numeros[i]+" ");
         }
         System.out.print("}\n");
          //Recorrer el array para contar la cantidad de pares e impares

        for(int i=0;i<numeros.length;i++){
           if (numeros[i]%2==0){
            pares++;
           }else{
            impares++;
           }
        }
        
        System.out.println("la cantidad de numeros pares es:"+pares);
        System.out.println("la cantidad de numeros impares es:"+impares);
    
    }
}
