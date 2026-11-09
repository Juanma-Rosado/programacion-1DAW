void main() {
  // Creo la variable numero
  int numero = Integer.parseInt(IO.readln("Introduce un número entero: "));

  // Creo una variable booleana que indique si es par o impar
  boolean par = numero % 2 == 0;

  // Imprimo el resultado
  IO.println("¿Es par?: " + par);
}