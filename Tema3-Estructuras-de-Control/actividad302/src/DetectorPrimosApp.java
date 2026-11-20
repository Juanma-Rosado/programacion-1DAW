void main() {
  // Imprimimos la cabecera
  IO.println("DETECTOR DE NUMEROS PRIMOS");

  // Solicitamos un número entero mayor de 1
  int num = Integer.parseInt(IO.readln("Introduce un número entero mayor que 1 para ver si es primo o no: "));

  // Inicializamos las variables
  boolean esPrimo = true;

  if (num > 1) {
    for (int i = 2; i < num; i++) {
      if (num % i == 0) {
        esPrimo = false;
        break;
      }
    }
    if (esPrimo) {
      IO.println("El número " + num + " es primo");
    } else {
      IO.println("El número " + num + " NO es primo");
    }
  } else {
    IO.println("Error. Introduce un número mayor que 1.");
  }
}