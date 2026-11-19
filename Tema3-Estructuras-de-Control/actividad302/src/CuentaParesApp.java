void main() {
  // Imprimimos la cabecera
  IO.println("CUENTA PARES");

  // Pedimos la cantidad de números pares a introducir
  int cantidadPares = Integer.parseInt(IO.readln("¿Cuántos números pares deseas introducir?: "));

  // Inicializamos la variable pares
  int pares = 0;

  // Creamos el bucle
  do {
    int num = Integer.parseInt(IO.readln("Introduce un número entero: "));

    if (num % 2 == 0) {
      pares++;
      if (pares < cantidadPares) {
        IO.println("Te quedan " + (cantidadPares - pares) + " números pares por introducir");
      }
    }
  } while (pares < cantidadPares);

  IO.println("¡Ya has introducido " + cantidadPares + " números pares!");
}