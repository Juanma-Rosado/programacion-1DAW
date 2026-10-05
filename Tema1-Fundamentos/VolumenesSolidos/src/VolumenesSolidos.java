void main() {
  // Creamos la constante PI
  final double PI = 3.1415926;
  
  // Imprimimos la cabecera
  IO.println("EXAMEN DE JUAN MANUEL ROSADO TRUJILLO. CÁLCULO DE VOLÚMENES");
  
  // Pedimos el radio
  double radio = Double.parseDouble(IO.readln("Introduzca el radio de la base: "));
  
  // Pedimos la altura del cono y el cilindro
  double altura = Double.parseDouble(IO.readln("Introduzca la altura del cono y el cilindro: "));
  
  // Calculamos el volumen del cono
  double volumenCono = (PI * (radio * radio) * altura) / 3;
  
  // Calculamos el volumen del cilindro
  int volumenCilindro = (int) (PI * (radio * radio) * altura);
  
  // Imprimimos los resultados
  IO.println("El cilindro con base de radio " + radio + " y altura " + altura + " tiene un volumen de " + volumenCilindro + ". El cono tiene un volumen de " + volumenCono);

}