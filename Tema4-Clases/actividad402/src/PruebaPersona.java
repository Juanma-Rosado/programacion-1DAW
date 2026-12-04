import prog.unidad04.actividad402.ejercicio03.Persona;

void main() {

  // Cabecera
  IO.println("PERSONAS");

  // Creamos una por defecto, otra con pocos y otra con muchos parámetros
  Persona persona1 = new Persona();
  Persona persona2 = new Persona("Paco", 17, 'H');
  Persona persona3 = new Persona("Paqui", 26, 'M', 76.6, 1.67);

  // Imprimimos las tres personas
  IO.println("Imprimimos las tres personas");
  IO.println(persona1);
  IO.println(persona2);
  IO.println(persona3);

  // Imprimimos los IMCs de las tres personas
  IO.println("Imprimimos los IMCs de las tres personas");
  IO.println("IMC Persona 1 = " + persona1.getIMC());
  IO.println("IMC Persona 2 = " + persona2.getIMC());
  IO.println("IMC Persona 3 = " + persona3.getIMC());

  // Imprimimos si los pesos son correctos
  IO.println("Imprimimos si los pesos de las personas es correcto o no");
  IO.println("Peso correcto Persona 1 = " + persona1.getPesoCorrecto());
  IO.println("Peso correcto Persona 2 = " + persona2.getPesoCorrecto());
  IO.println("Peso correcto Persona 3 = " + persona3.getPesoCorrecto());

  // Imprimimos si las personas son o no mayores de edad
  IO.println("Son las personas mayores de edad?");
  IO.println("Persona 1: " + (persona1.esMayorDeEdad() ? "si" : "no"));
  IO.println("Persona 2: " + (persona2.esMayorDeEdad() ? "si" : "no"));
  IO.println("Persona 3: " + (persona3.esMayorDeEdad() ? "si" : "no"));
}
