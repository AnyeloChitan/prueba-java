import java.util.Scanner;

public class Ejemplo1For {
    public static void main(String[] args) {
Scanner sc= new Scanner(System.in);

System.out.println("Digite un numero filas");
int numeroFilas=sc.nextInt();

System.out.println("Digite un numero columnas");
int numeroColumnas=sc.nextInt();

for(int i=1;i<=numeroFilas;i++){

    for(int j=1;j<=numeroColumnas;j++){
        System.out.print((int)(Math.random()*100+1)+"  ");
    }
    System.out.println();
}

}
}