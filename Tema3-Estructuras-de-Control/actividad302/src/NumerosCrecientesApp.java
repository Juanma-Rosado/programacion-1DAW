void main() {
  // Imprimimos la cabecera
  IO.println("NÚMEROS CRECIENTES");

  int anterior = Integer.parseInt(IO.readln("Introduce un número entero: "));
  int actual = Integer.parseInt(IO.readln("Introduce ahora un número mayor que " + anterior + " (Introduce un número menor o igual para terminar): "));

  while (actual > anterior) {
    anterior = actual;
    actual = Integer.parseInt(IO.readln("Introduce ahora un número mayor que " + anterior + " (Introduce un número menor o igual para terminar): "));
  }

  IO.println("El número " + actual + " no es mayor que el número anterior " + anterior + ". Terminando");
}