import java.util.Scanner;
public class App {
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
         int opcion; 
        System.out.println("Introduce los 3 lados del trinagulo: ");
        System.out.println("\n Slide 1: "); double slide1 = sc.nextDouble();
        System.out.println("\n Slide 2: "); double slide2 = sc.nextDouble(); 
        System.out.println("\n Slide 3: "); double slide3 = sc.nextDouble();
        System.out.println("\n Introduce el color: "); String color = sc.nextLine();
        System.out.println("\n ¿El triangulo esta relleno?: "); boolean filled = sc.nextBoolean();
        
        Triangle triagulo1 = new Triangle(slide1, slide2, slide3);



    }

}
    

