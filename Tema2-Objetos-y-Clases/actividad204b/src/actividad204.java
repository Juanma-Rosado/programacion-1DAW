void main() {
  // Solicitamos el primer número complejo al usuario
  IO.println("Primer número complejo");
  IO.println("-----------------------");
  double parteReal1 = Double.parseDouble(IO.readln("Introduce la parte real del primer número: "));
  double parteImaginaria1 = Double.parseDouble(IO.readln("Introduce la parte imaginaria del primer número: "));
  
  // Solicitamos el segundo número complejo al usuario
  IO.println();
  IO.println("Segundo número complejo");
  IO.println("-----------------------");
  double parteReal2 = Double.parseDouble(IO.readln("Introduce la parte real del segundo número: "));
  double parteImaginaria2 = Double.parseDouble(IO.readln("Introduce la parte imaginaria del segundo número: "));
  
  // Instanciamos la clase
  Complejo complejo1 = new Complejo(parteReal1,parteImaginaria1);
  Complejo complejo2 = new Complejo(parteReal2,parteImaginaria2);
  
  // Imprimimos la suma
  IO.println("La suma es: " + complejo1.sumar(complejo2));
  
  // Imprimimos la diferencia 
  IO.println("La diferencia es: " + complejo1.restar(complejo2));
  
  // Imprimimos el producto
  IO.println("El producto es: " + complejo1.multiplicar(complejo2));
  
  // Imprimimos la división
  IO.println("La división es: " + complejo1.dividir(complejo2));

}