void main() {
  // Pedimos un numero entero
  int numeroEntero = Integer.parseInt(IO.readln("Introduce un número entero: "));

  // Calculamos si es par o impar
  boolean par = numeroEntero % 2 == 0;

  // Imprimimos el resultado
  IO.println("¿Es par?: " + par);

}