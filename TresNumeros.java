
import java.util.Scanner;

public class TresNumeros {
    public static void main(String[] args) {
Scanner entrada = new Scanner(System.in);
int nume1;
int nume2;
int nume3;
int suma;
int promedio;
int producto;
int mayor, menor;

System.out.println("escribe un numero");
nume1 = entrada.nextInt();
System.out.println("escribe otro numero");
nume2 = entrada.nextInt();
System.out.println("escribe otro numero");
nume3 = entrada.nextInt();

suma = (nume1 + nume2 + nume3);
promedio = (suma / 3);
producto = (nume1 * nume2 * nume3);
mayor = nume1;
menor = nume1;
if(nume2 > mayor) mayor = nume2;

 if(nume3 > mayor) mayor = nume3;

if(nume2 < menor) menor = nume2;
 if(nume3 < menor) menor = nume3;
        

System.out.println("la suma es" + suma);
System.out.println("el promedio es" + promedio);
System.out.println("el producto es" + producto);
System.out.println("el numero mayor es" + mayor);
System.out.println("el numero menor es" + menor);


}
}


    
