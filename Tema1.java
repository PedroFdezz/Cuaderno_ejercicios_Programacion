T1E01
public class T1E01 {
    public static void main (String[] args) {
        ;
        System.out.println("Me llamo Brutus");
        System.out.println("Estudio el ciclo de Daw");
        System.out.println("Este es mi primer programa en IntelliJ");
    }
}

T1E02
public class T1E02 {
    public static void main (String[] args) {
        System.out.println("Inicio del programa");
        System.out.println("Calculando...");
        System.out.println("Fin del programa");
    }
}

T1E03
  public class T1E03 {
    public static void main (String[] args) {
        int nota1 = 6;
        int nota2 = 8;
        int nota3 = 7;
        //El resultado da 16 porque está sumando int1 + int2+ la división de nota3 /3, lo que da 16,33 periodico.
        //Para que el resultado diera 7.0 tendría que dividir el total de la suma de las notas entre 3.
        // Corregido sería así:
        int nota_total = nota1 + nota2 + nota3;
        double media = nota_total /3;
        System.out.println("Media: " + media);

    }
}

T1E04
  public class T1E04 {
    public static void main (String[] args) {
        //ENTRADA
        double coste_pizza = 9.50;
        int numero_pizzas = 3;
        double envio = 2;
        //PROCESO
        double subtotal = coste_pizza * numero_pizzas;
        double total = subtotal + envio;
        //SALIDA
        System.out.println("Pizzas: " + numero_pizzas +  " x "  + coste_pizza + " €");
        System.out.println("Subtotal = " + subtotal + "€");
        System.out.println("Envio: " + envio + "€");
        System.out.println("Total: " + total +"€");

    }
}

T1E05
  public class T1E05 {
    public static void main (String[] args) {

        int radio = 5;
        final double PI = 3.14159;
        double area = PI * radio * radio;
        double perimetro = 2 * PI * radio;
        System.out.println("Área: " + area);
        System.out.println("Perimetro: " + perimetro);


    }
}

T1E06
  public class T1E06 {
    public static void main (String[] args) {
        //INICIO = óvalo = main
        int minutosTotales = 135;
        int horasTotales = minutosTotales / 60;
        int minutos = minutosTotales % 60;
        System.out.println(minutosTotales + " minutos son " + horasTotales + " horas y " + minutos + " min");
    }
}
   //con 59: 59 minutos son 0 horas y 59 min
   //con 600: 600 minutos son 10 horas y 0 min

T1E07
    public class T1E07 {
      public static void main (String[] args) {
        int a = 7;
        int b = 5;
        double random = Math.random();
        int suma = a + b;
        System.out.println("Suma: " + suma);
        System.out.println("Número aleatorio: " + random);
        /* a) La variable que cambia es el print de random.
           b) El primer print si que sería determinista, mientras que el segundo no.
           c) Incumple la característica del determinismo, ya que con mismos datos de
            entrada imprime distintos resultados.*/

    }
}

T1E08
    public class T1E08 {
      public static void main(String[] args) {
        long n = 100_000_000L;

        long inicio = System.nanoTime(); //pulsar crono
        long suma = 0;
        for (long i = 1; i <= n; i++) {
            suma += i;
        }
        long tiempo1 = System.nanoTime() - inicio; //parar crono: hora actual - inicio
        System.out.println("Bucle: " + suma + " en " + (tiempo1/1_000_000.0) + " ms.");

        long inicio2 = System.nanoTime();
        long suma2 = n*(n+1)/2;
        long tiempo2 = System.nanoTime() - inicio2;
        System.out.println("Fórmula: " + suma2 + " en " + (tiempo2/1_000_000.0) + " ms.");
          /*Ambas soluciones son eficaces, porque obtienen el mismo resultado correto, pero la fórmula de Gauss es mucho más eficiente:
          - El bucle hace una suma por cada número, 100 millones de operaciones.
          - Mientras que la fórmula hace siempre 3 operaciones (suma, multiplicación y división).*/
          
    }
}
   
T1E09
    public class T1E09 {
    public static void main(String[] args) {

        for (int n = 10; n <= 1000; n*=10) {

            long operacionesA = 0;
            for (int m= 0; m<n; m++) {
                operacionesA++;

            }
            long operacionesB = 0;
            for(int m = 0; m<n; m++) {
                for(int k= 0; k<n; k++) {
                    operacionesB++;
                }
            }
            System.out.println("n = " + n+ "  -> A: " + operacionesA + " operaciones" + "  | B: " + operacionesB + " operaciones");
        }
    }
}
            /*  1. Cuando n se multiplica por 10, A se multiplica por 10 y B por 100,
                2. Con n = 1000, B hace 1000 veces más operaciones que A.
                3. A es O(n): hace tantas operaciones como vale n (crece igual que n).
                   B es O(n²): por cada una de las n vueltas del bucle de fuera, el de dentro
                   da otras n, así que hace n * n operaciones.
                */


