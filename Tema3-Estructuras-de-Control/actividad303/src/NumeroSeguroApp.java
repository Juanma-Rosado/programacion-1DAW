void main() {
  // Imprimimos la cabecera
  IO.println("INTRODUCCIÓN DE NÚMERO SEGURA");

  // Solicitamos un número entero
  try {
    int num = Integer.parseInt(IO.readln("Introduce un número entero: "));
    IO.println("El número introducido es " + num);
  } catch (NumberFormatException e) {
    IO.println("El dato introducido no es un número válido");
  }
}