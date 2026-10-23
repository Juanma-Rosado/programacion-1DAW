void main() {
  // Imprimo la explicación
  IO.println("""
      Las dos primeras líneas se imprimen con normalidad.
      En la tercera, persona3.edad intenta acceder a un atributo
      a través de una referencia null, lo que lanza NullPointerException
      y termina el programa. Esa tercera línea no llega a imprimir nada.
      """);
  
  
  // Programa ejercicio 5
  Persona persona1 = new Persona();
  persona1.edad = 25;
  persona1.peso = 40.5;
  Persona persona2 = new Persona();
  persona2.edad = 35;
  persona2.peso = 55.6;
  Persona persona3 = persona2;
  persona3.edad = 40;
  // persona3 = null;
  IO.println("Edad persona1 = " + persona1.edad);
  IO.println("Edad persona2 = " + persona2.edad);
  IO.println("Edad persona3 = " + persona3.edad);
  
}

