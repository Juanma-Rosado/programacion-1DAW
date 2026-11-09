void main() {
  // Imprimo la cabecerea
  IO.println("TABLA DE MULTIPLICAR DE.....");

  // Solicitamos un numero entero
  int num = Integer.parseInt(IO.readln("¿De qué número entero quieres mostrar su tabla de multiplicar?: "));

  // Imprimimos
  IO.println("Tabla del " + num);

  for (int contador = 1; contador <= 10; contador++) {
    IO.println(num + " X " + contador + " = " + (num * contador));
  }

}