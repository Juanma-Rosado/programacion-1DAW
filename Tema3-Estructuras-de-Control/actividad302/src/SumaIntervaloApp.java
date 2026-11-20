void main() {
  // Imprimimos la cabecera
  IO.println("SUMA DE UN INTERVALO");

  // Inicializamos las variables
  int num1;
  int num2;
  int suma = 0;

  // Comprobamos que el número 1 sea menor o igual que el número 2
  do {
    // Solicitamos el número de comienzo del intervalo
    num1 = Integer.parseInt(IO.readln("Introduce el número de comienzo del intervalo: "));
    // Solicitamos el número de fin del intervalo
    num2 = Integer.parseInt(IO.readln("Introduce el número de fin del intervalo: "));
    if (num1 > num2) {
      // Mensaje de error
      IO.println("Error. El número de inicio (" + num1 + ") debe ser menor o igual al de final (" + num2 + "). Inténtelo de nuevo.");
    }
  } while (num1 > num2);
  // Bucle principal
  for (int i = num1; i <= num2; i++) {
    suma += i;
  }
  // Imprimimos el resultado
  IO.println("La suma de los números desde el " + num1 + " hasta " + num2 + " vale " + suma);
}