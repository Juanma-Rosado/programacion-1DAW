void main() {
  // Imprimimos la cabecera
  IO.println("MAYOR DE DOS NÚMEROS");
  
  // Solicitamos los 2 numeros
  int num1 = Integer.parseInt(IO.readln("Introduce el primer número: "));
  int num2 = Integer.parseInt(IO.readln("Introduce el segundo número: "));
  
  // Comparamos ambos numeros
  int mayor = (num1 > num2) ? num1 : num2;
  
  // Imprimimos el resultado
  IO.println("El número mayor es " + mayor);
  
}