void main() {
  // Imprimimos la cabecera
  IO.println("BUSCA NÚMEROS");

  // Inicializamos las variables
  int num;
  int cantidadIntroducidos = 0;

  // Do while
  do {
    num = Integer.parseInt(IO.readln("Introduzca un número entero positivo (0 para terminar): "));
    if (num < 0) {
      IO.println("Error. Has introducido un número negativo. Programa terminado");
      break;
    }
    if (num > 0) {
      cantidadIntroducidos++;
    }
  } while (num != 0);
  if (num == 0) {
    IO.println("La cantidad de números introducidos es de: " + cantidadIntroducidos);
  }
  IO.println("FIN DEL PROGRAMA");
}