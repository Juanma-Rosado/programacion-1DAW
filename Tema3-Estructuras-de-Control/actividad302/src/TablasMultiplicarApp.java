void main() {
  // Imprimimos la cabecera
  IO.println("TABLAS DE MULTIPLICAR");

  // Bucle
  for (int i = 1; i <= 10; i++) {
    IO.println();
    IO.println("Tabla del " + i);
    IO.println("------------");
    for (int j = 1; j <= 10; j++) {
      IO.println(i + " X " + j + " = " + i * j);
    }
  }
}