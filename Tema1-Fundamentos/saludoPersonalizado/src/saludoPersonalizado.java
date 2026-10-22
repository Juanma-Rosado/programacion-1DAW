public void main() {
  // Pedimos al usuario su nombre
  String nombre = IO.readln("Introduce tu nombre: ");
  int edad = Integer.parseInt(IO.readln("Introduce tu edad: "));
  IO.println("Hola " + nombre + ", el año que viene tendrás " + (edad + 1) + " años.");
  
  
}