import java.util.Scanner;
import java.util.Random;   
// The main method must be in a class named "Main".
class Main {
    public static void main(String[] args) {
         int intentos = 1;
         int numeroAleatorio = new Random().nextInt(100);
        Scanner teclado = new Scanner(System.in);
        while (intentos <= 5){
          System.out.println("Ingrese su numero secreto");
          int numeroUsuario = teclado.nextInt();
            
           if (numeroUsuario < numeroAleatorio) {
             System.out.println("El numero es mayor");
          }else if (numeroUsuario > numeroAleatorio){
             System.out.println("El numero es menor");
          }else if (numeroUsuario == numeroAleatorio){
              System.out.println("Felicidades el numero correcto es: "+numeroAleatorio);
          }else if(numeroUsuario > 100){
             System.out.println("El numero ingresado debe ser del 1 al 100");
             break;
         }
           intentos++; 
        } 
        if (intentos > 5) {
            System.out.println("Se acabaron tus intentos. El numero era: " + numeroAleatorio);
        }
    }
}
