void main() {
  // Imprimimos la cabecera
  IO.println("SumaParesIntervaloApp");

  // Solicitamos el número de comienzo del intervalo
  int num1;
  int num2;
  int suma = 0;

  // Verificamos que el num1 sea menor que el num2
  do {
    num1 = Integer.parseInt(IO.readln("Introduce el número de comienzo del intervalo: "));
    num2 = Integer.parseInt(IO.readln("Introduce el número de fin del intervalo: "));
    if (num1 > num2) {
      IO.println("Error. El número de inicio (" + num1 + ") debe ser menor o igual al de final (" + num2 + "). Inténtelo de nuevo.");
    }
  } while (num1 > num2);
  for (int i = num1; i <= num2; i++) {
    if (i % 2 == 0) {
      suma += i;
    }
  }
  IO.println("La suma de los números pares comprendidos entre " + num1 + " y " + num2 + " vale " + suma);

}