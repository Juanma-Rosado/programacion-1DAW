void main() {
  // Imprimimos la cabecera
  IO.println("NÚMEROS DEL 1 AL 100");
  
  // Bucle
  for (int fila = 0; fila < 10; fila++) {
    for (int col = 0; col <= 10; col++) {
      IO.print(fila * 10 + col + "\t");
    }
    IO.println();
  }
}