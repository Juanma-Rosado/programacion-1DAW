void main() {
  // Solicitamos el nombre
  String nombre = IO.readln("Dime tu nombre: ");
  
  // Solicitamos la edad
  int edad = Integer.parseInt(IO.readln("Introduce tu edad: "));
  
  // Imprimimos el nombre
  IO.print("Su nombre es "+nombre);
  
  // Sumamos 5 a
  edad += 5;
  IO.println(", dentro de 5 años su edad será de "+edad+" años");
  
  
}
