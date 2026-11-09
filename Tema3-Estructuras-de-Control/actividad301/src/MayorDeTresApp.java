void main() {
  // Imprimimos la cabecera
  IO.println("MAYOR DE TRES NÚMEROS");

  // Solicitamos los números
  int num1 = Integer.parseInt(IO.readln("Introduce el primer número: "));
  int num2 = Integer.parseInt(IO.readln("Introduce el segundo número: "));
  int num3 = Integer.parseInt(IO.readln("Introduce el tercer número: "));

  // Hacemos los calculos
  int mayorProvisional = (num1 > num2) ? num1 : num2;
  int mayorFinal = (num3 > mayorProvisional) ? num3 : mayorProvisional;

  // Imprimimos el resultado
  IO.println("El número mayor es " + mayorFinal);

}