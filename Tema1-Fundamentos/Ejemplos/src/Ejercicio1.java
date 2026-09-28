void main() {
  
  //Pido el primer numero
  int num1 = Integer.parseInt(IO.readln("Introduce el primer número: "));
  
  //Pido el segundo numero
  int num2 = Integer.parseInt(IO.readln("Introduce el segundo número: "));
  
  //Suma
  IO.println("La suma de "+(num1)+" y "+(num2)+" es: "+(num1+num2));
  
  //Resta
  IO.println("La resta de "+(num1)+" y "+(num2)+" es: "+(num1-num2));
  
  //Producto
  IO.println("El producto de "+(num1)+" y "+(num2)+" es: "+(num1*num2));
  
  //Division
  IO.println("La división de "+(num1)+" y "+(num2)+" es: "+(num1/num2));
  
  //Módulo
  IO.println("El módulo de "+(num1)+" y "+(num2)+" es: "+(num1%num2));
  
  //Media
  IO.println("La media de "+(num1)+" y "+(num2)+" es: "+(num1+num2)/2.0);
}
