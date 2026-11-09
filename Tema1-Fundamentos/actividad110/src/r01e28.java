void main() {
  // Pido la edad de la primera persona
  int edad1 = Integer.parseInt(IO.readln("Introduce la edad de la primera persona: "));

  // Pido la edad de la segunda persona
  int edad2 = Integer.parseInt(IO.readln("Introduce la edad de la segunda persona: "));

  // Pido la edad de la tercera persona
  int edad3 = Integer.parseInt(IO.readln("Introduce la edad de la tercera persona: "));

  // Creo una variable boleana para ver si la primera persona es mayor que la
  // segunda
  boolean persona1MayorPersona2 = edad1 > edad2;

  // Creo una variable boleana para ver si la segunda persona es mayor que la
  // tercera
  boolean persona2MayorPersona3 = edad2 > edad3;

  // Imprimo los resultados
  IO.println("¿Es la primera persona mayor que la segunda?: " + persona1MayorPersona2);
  IO.println("¿Es la segunda persona mayor que la tercera?: " + persona2MayorPersona3);

}