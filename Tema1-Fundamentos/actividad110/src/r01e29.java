void main() {
  // Pedimos un numero real
  double numero = Double.parseDouble(IO.readln("Introduce un número real: "));

  // Creamos una variable boleana para ver si un numero esta entre 20 y 29
  // (incluidos)
  boolean entre20Y29 = numero >= 20 && numero < 30;

  // Imprimimos el resultado
  IO.println("¿El número esta entre 20 y 29 (Estos incluidos)?: " + entre20Y29);

}