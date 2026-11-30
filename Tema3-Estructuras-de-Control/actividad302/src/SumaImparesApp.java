void main() {
  IO.println("SUMA NÚMEROS IMPARES");

  int num;
  int suma = 0;

  for (int i = 0; i < 10; i++) {
    num = Integer.parseInt(IO.readln("Introduzca un número entero: "));

    if (num % 2 == 0) {
      continue; // es par: se ignora y pasa a la siguiente vuelta
    }

    suma += num;
  }

  IO.println("La suma de los números impares es de: " + suma);
  IO.println("FIN DEL PROGRAMA");
}