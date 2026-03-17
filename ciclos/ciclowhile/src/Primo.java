import java.util.Scanner;
public class Primo{
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int numero=0;
        boolean esPrimo=true;
       
        while(numero<=0){
            System.out.println("Digite un numero");
            numero=sc.nextInt(); 
            if (numero<0) {
                System.out.println("El numero debe ser positivo");                
            }

        }

        System.out.println("Digite un numero");
        numero=sc.nextInt();
       
        for(int i=2;i<numero;i++){

            if(numero%i==0){
                //no es primo
                esPrimo=false;
                break;
            }

        }

        if(esPrimo){
            System.out.println("El numero "+numero+" es primo");
        }else{
            System.out.println("El numero "+numero+" no es primo"); 
        }
    }
}