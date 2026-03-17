import java.util.Scanner;

public class ejercicio2 {
    public static void main(String[] args) {
        //declarar variables
        double peso,caloriasQuemadas=0;
        String actividad;
        int duracion;

        Scanner sc=new Scanner(System.in);

        System.out.println("Programa para calcular calorias");

        System.out.println("Digite su peso");
         peso=sc.nextInt();
         sc.nextLine();

        System.out.println("Elija una actividad: caminar / correr/ nadar");
        actividad= sc.nextLine().toLowerCase().trim();

        System.out.println("digite la duracion de la actividad");
        duracion=sc.nextInt();
        if(duracion<30){
            if (actividad.equals("caminar")) {
                caloriasQuemadas=3*duracion*peso;                
            }else if(actividad.equals("correr")){
                caloriasQuemadas=8*duracion*peso;
            }else if(actividad.equals("nadar")){
                caloriasQuemadas=6*duracion*peso;
            }else{
                System.out.println("opcion no valida");
            }
        }else{
            if (actividad.equals("caminar")) {
                caloriasQuemadas=5*duracion*peso;
            }else if (actividad.equals("correr")){
                caloriasQuemadas=10*duracion*peso;
            }else if(actividad.equals("nadar")){
                caloriasQuemadas=9*duracion*peso;
            }else{
                System.out.println("opcion no valida");
            }
        }
        System.out.println("la cantidad de calorias quemadas al "+actividad+" por "+duracion+ " minutos es: "+caloriasQuemadas);
    }
}
