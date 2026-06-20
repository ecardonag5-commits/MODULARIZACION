
package ModularizacionEsau;

import java.util.Scanner;
import java.util.Random;

public class ModularizacionEsau {

    static Scanner entrada = new Scanner(System.in);

    public static void main(String[] args) {

        int opcion;

        do {
            mostrarMenu();
            opcion = leerEnteroSeguro("Seleccione una opción: ");

            switch (opcion) {
                case 1:
                    calculadora();
                    break;
                case 2:
                    validarContrasena();
                    break;
                case 3:
                    numerosPrimos();
                    break;
                case 4:
                    sumaNumerosPares();
                    break;
                case 5:
                    conversionTemperatura();
                    break;
                case 6:
                    contadorVocales();
                    break;
                case 7:
                    factorial();
                    break;
                case 8:
                    juegoAdivinanza();
                    break;
                case 9:
                    intercambioNumeros();
                    break;
                case 10:
                    tablaMultiplicar();
                    break;
                case 0:
                    System.out.println("Saliendo del programa...");
                    break;
                default:
                    System.out.println("Opción inválida.");
            }

        } while (opcion != 0);

        entrada.close();
    }

    
    // =========================
    // CONTADOR DE VOCALES
    // =========================
    public static void contadorVocales() {

        entrada.nextLine(); // limpiar buffer

        System.out.println("\n--- CONTADOR DE VOCALES ---");
        System.out.print("Ingrese una frase: ");
        String texto = entrada.nextLine().toLowerCase();

        int contador = 0;

        for (int i = 0; i < texto.length(); i++) {
            char letra = texto.charAt(i);

            if (letra == 'a' || letra == 'e' || letra == 'i' ||
                letra == 'o' || letra == 'u') {
                contador++;
            }
        }

        System.out.println("La frase contiene " + contador + " vocales.");
    }   
    
    
 // =========================
 // FACTORIAL
 // =========================
 public static void factorial() {

     System.out.println("\n--- CÁLCULO DE FACTORIAL ---");
     int numero = leerEnteroSeguro("Ingrese un número entero no negativo: ");

     if (numero < 0) {
         System.out.println("No se puede calcular factorial de números negativos.");
         return;
     }

     long resultado = 1;

     for (int i = 1; i <= numero; i++) {
         resultado *= i;
     }

     System.out.println(numero + "! = " + resultado);
 }
 
 
//=========================
//JUEGO DE ADIVINANZA
//=========================
public static void juegoAdivinanza() {

  System.out.println("\n--- JUEGO DE ADIVINANZA ---");
  System.out.println("Estoy pensando en un número entre 1 y 100...");

  Random random = new Random();
  int numeroSecreto = random.nextInt(100) + 1;

  int intento;
  int contadorIntentos = 0;

  do {
      intento = leerEnteroSeguro("Ingrese su intento: ");
      contadorIntentos++;

      if (intento < numeroSecreto) {
          System.out.println("Muy bajo...");
      } else if (intento > numeroSecreto) {
          System.out.println("Muy alto...");
      } else {
          System.out.println("¡Correcto! 🎉");
          System.out.println("Lo lograste en " + contadorIntentos + " intentos.");
      }

  } while (intento != numeroSecreto);
}


//=========================
//INTERCAMBIO DE NÚMEROS
//=========================
public static void intercambioNumeros() {

 System.out.println("\n--- INTERCAMBIO DE NÚMEROS ---");

 int num1 = leerEnteroSeguro("Ingrese el primer número: ");
 int num2 = leerEnteroSeguro("Ingrese el segundo número: ");

 System.out.println("Antes del intercambio:");
 System.out.println("Número 1 = " + num1);
 System.out.println("Número 2 = " + num2);

 // Variable auxiliar
 int auxiliar = num1;
 num1 = num2;
 num2 = auxiliar;

 System.out.println("Después del intercambio:");
 System.out.println("Número 1 = " + num1);
 System.out.println("Número 2 = " + num2);
}


//=========================
//TABLA DE MULTIPLICAR
//=========================
public static void tablaMultiplicar() {

 System.out.println("\n--- TABLA DE MULTIPLICAR ---");

 int numero = leerEnteroSeguro("Ingrese un número: ");

 System.out.println("Tabla del " + numero + ":");

 for (int i = 1; i <= 10; i++) {
     System.out.println(numero + " x " + i + " = " + (numero * i));
 }
}



    // =========================
    // MÉTODO MENÚ
    // =========================
    public static void mostrarMenu() {
        System.out.println("\n===== MENÚ PRINCIPAL =====");
        System.out.println("1. Calculadora básica");
        System.out.println("2. Validación de contraseña");
        System.out.println("3. Números primos");
        System.out.println("4. Suma de números pares");
        System.out.println("5. Conversión de temperatura");
        System.out.println("6. Contador de vocales");
        System.out.println("7. Cálculo de factorial");
        System.out.println("8. Juego de adivinanza");
        System.out.println("9. Intercambio de números");
        System.out.println("10. Tabla de multiplicar");
        System.out.println("0. Salir");
    }

    // =========================
    // LECTOR SEGURO CON TRY-CATCH
    // =========================
    public static int leerEnteroSeguro(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                return Integer.parseInt(entrada.nextLine());
            } catch (Exception e) {
                System.out.println("Error: Debe ingresar un número válido.");
            }
        }
    }
    
    
    public static double leerDoubleSeguro(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                return Double.parseDouble(entrada.nextLine());
            } catch (Exception e) {
                System.out.println("Error: Debe ingresar un número válido.");
            }
        }
    }
    
    
    public static double celsiusAFahrenheit(double celsius) {
        return (celsius * 9 / 5) + 32;
    }
    

    public static double fahrenheitACelsius(double fahrenheit) {
        return (fahrenheit - 32) * 5 / 9;
    }
    
    
    
    // =========================
    // MÉTODOS VACÍOS (...)
    // =========================
    public static void calculadora() {

        System.out.println("\n--- CALCULADORA BÁSICA ---");

        double num1, num2, resultado;
        int opcion;

        System.out.print("Ingrese el primer número: ");
        num1 = Double.parseDouble(entrada.nextLine());

        System.out.print("Ingrese el segundo número: ");
        num2 = Double.parseDouble(entrada.nextLine());

        System.out.println("1. Sumar");
        System.out.println("2. Restar");
        System.out.println("3. Multiplicar");
        System.out.println("4. Dividir");

        opcion = leerEnteroSeguro("Seleccione operación: ");

        switch (opcion) {
            case 1:
                resultado = num1 + num2;
                System.out.println("Resultado: " + resultado);
                break;

            case 2:
                resultado = num1 - num2;
                System.out.println("Resultado: " + resultado);
                break;

            case 3:
                resultado = num1 * num2;
                System.out.println("Resultado: " + resultado);
                break;

            case 4:
                if (num2 != 0) {
                    resultado = num1 / num2;
                    System.out.println("Resultado: " + resultado);
                } else {
                    System.out.println("Error: No se puede dividir entre 0.");
                }
                break;

            default:
                System.out.println("Operación inválida.");
        }
    }
    public static void validarContrasena() {

        System.out.println("\n--- VALIDACIÓN DE CONTRASEÑA ---");

        String contrasenaCorrecta = "Java123";                                   // *-*
        String ingreso;
        int intentos = 3;
        boolean acceso = false;


        while (intentos > 0) {

            System.out.print("Ingrese la contraseña: ");
            ingreso = entrada.nextLine();

            if (ingreso.equals(contrasenaCorrecta)) {
                acceso = true;
                break;
            } else {
                intentos--;
                System.out.println("Contraseña incorrecta. Intentos restantes: " + intentos);
            }
        }

        if (acceso) {
            System.out.println("Acceso concedido.");
        } else {
            System.out.println("Acceso bloqueado.");
        }
    }
    public static void numerosPrimos() {

        System.out.println("\n--- NÚMEROS PRIMOS ---");

        int numero = leerEnteroSeguro("Ingrese un número: ");

        if (esPrimo(numero)) {
            System.out.println(numero + " es un número primo.");
        } else {
            System.out.println(numero + " no es un número primo.");
        }
    }
    public static void sumaNumerosPares() {

        System.out.println("\n--- SUMA DE NÚMEROS PARES ---");

        int numero;
        int suma = 0;

        numero = leerEnteroSeguro("Ingrese un número (0 para terminar): ");

        while (numero != 0) {

            if (numero % 2 == 0) {
                suma += numero;
            }

            numero = leerEnteroSeguro("Ingrese otro número (0 para terminar): ");
        }

        System.out.println("La suma de los números pares es: " + suma);
    }
    public static void conversionTemperatura() {

        System.out.println("\n--- CONVERSIÓN DE TEMPERATURA ---");

        System.out.println("1. Celsius a Fahrenheit");
        System.out.println("2. Fahrenheit a Celsius");

        int opcion = leerEnteroSeguro("Seleccione una opción: ");

        switch (opcion) {
            case 1:
                double celsius = leerDoubleSeguro("Ingrese temperatura en Celsius: ");
                double resultadoF = celsiusAFahrenheit(celsius);
                System.out.println("Resultado: " + resultadoF + " °F");
                break;

            case 2:
                double fahrenheit = leerDoubleSeguro("Ingrese temperatura en Fahrenheit: ");
                double resultadoC = fahrenheitACelsius(fahrenheit);
                System.out.println("Resultado: " + resultadoC + " °C");
                break;

            default:
                System.out.println("Opción inválida.");
        }
    }
    
    
    
    public static boolean esPrimo(int numero) {

        if (numero <= 1) {
            return false;
        }
        for (int i = 2; i < numero; i++) {
            if (numero % i == 0) {
                return false;
            }
        }

        return true;
    }
    
    
    
    
}

