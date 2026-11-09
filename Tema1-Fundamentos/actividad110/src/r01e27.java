void main() {
  // Pedimos la edad de la persona
  int edad = Integer.parseInt(IO.readln("Introduce tu edad: "));

  // Creamos una variable boleana para ver si puede obtener el permiso de conducir
  boolean puedeObtenerPermiso = edad >= 18;

  // Imprimimos el resultado
  IO.println("¿Puedes obtener el permiso de conducir?: " + puedeObtenerPermiso);

}