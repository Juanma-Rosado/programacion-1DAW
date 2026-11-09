void main() {
  // Imprimimos la cabecera
  IO.println("NÚMEROS POSITIVOS Y NEGATIVOS");

  int num;
  do {
    // Solicitamos un número entero
    num = Integer.parseInt(IO.readln("Introduce un número entero (0 para terminar): "));
    if (num > 0) {
      IO.println("El número " + num + " es positivo");
    } else if (num < 0){
      IO.println("El número " + num + " es negativo");
    }
  } while (num != 0);

}
