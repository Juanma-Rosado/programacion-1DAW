void main() {
  // Imprimimos la cabecera
  IO.println("CONTADOR DE POSITIVOS");

  // Programa principal
  int contador = 0;
  double num;

  do {
    num = Double.parseDouble(IO.readln("Introduce un número entero positivo o cero (negativo para terminar): "));
    if (num >= 0) {
      contador++;
    }
  } while (num >= 0);

  // Imprimimos el final del programa al salir del bucle
  IO.println("Has introducido " + contador + " números positivos");

}