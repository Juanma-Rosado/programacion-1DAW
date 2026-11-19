void main() {
  // Imprimimos la cabecera
  IO.println("CÁLCULO DE FACTORIAL");

  // Solicitamos un número mayor que cero para calcular su factorial
  int num = Integer.parseInt(IO.readln("Introduce un número entero mayor que cero para calcular su factorial: "));

  // Inicializamos las variables
  long fac = 1;

  // Verificamos que el número sea mayor que 0 y ejecutamos el bucle
  if (num > 0) {
    for (int i = 2; i <= num; i++) {
      fac *= i;
    }
  } else {
    IO.println("Error. Introduce un número mayor que 0");
  }

  // Imprimimos el resultado
  IO.println("El factorial de " + num + " vale " + fac);
}