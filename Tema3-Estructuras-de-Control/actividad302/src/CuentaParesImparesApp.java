void main() {
  // Imprimimos la cabecera
  IO.println("CUENTA PARES O IMPARES");

  // Solicitamos cuantos números se van a introducir
  int numIntroducir = Integer.parseInt(IO.readln("¿Cuántos números deseas introducir?: "));
  int par = 0;
  int impar = 0;

  // Programa principal
  for (int contador = 1; contador <= numIntroducir; contador++) {
    int num = Integer.parseInt(IO.readln("Introduce el número " + contador + ": "));
    // Es par o impar
    if (num % 2 == 0) {
      IO.println("El número " + num + " es par");
      par++;
    } else {
      IO.println("El número " + num + " es impar");
      impar++;
    }
  }

  IO.println("Se han introducido " + par + " números pares y " + impar + " números impares");
  IO.println("Fin del programa");
}