void main() {
  // Imprimo la cabecera
  IO.println("¿PAR o IMPAR?");
  
  // Solicito un numero entero al usuario
  int num = Integer.parseInt(IO.readln("Introduce un número entero: "));

  // Calculo si el número es par o impar e imprimo el resultado
  if (num % 2 == 0) {
    IO.println("El número " + num + " es par");
  } else {
    IO.println("El número " + num + " es impar");
  }
  
}