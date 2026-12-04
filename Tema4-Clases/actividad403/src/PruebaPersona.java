import prog.unidad04.actividad403.ejercicio02.Persona;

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

  // Intentamos crear una persona con edad incorrecta. Debe fallar con una
  // excepción
  try {
    IO.println("Intentando crear una persona con edad incorrecta");
    Persona personaMala = new Persona("Loli", -1, 'M', 77.7, 1.88);
    IO.println("Error. Se ha permitido crear una persona con edad incorrecta");
  } catch (IllegalArgumentException e) {
    IO.println("OK. Se ha impedido la creación de la persona con la edad incorrecta");
  }
  // Intentamos crear una persona con sexo incorrecto. Debe fallar con una
  // excepción
  try {
    IO.println("Intentando crear una persona con sexo incorrecto");
    Persona personaMala = new Persona("Loli", 19, 'j', 77.7, 1.88);
    IO.println("Error. Se ha permitido crear una persona con sexo incorrecto");
  } catch (IllegalArgumentException e) {
    IO.println("OK. Se ha impedido la creación de la persona con sexo incorrecto");
  }
  // Intentamos crear una persona con peso incorrecto. Debe fallar con una
  // excepción
  try {
    IO.println("Intentando crear una persona con peso incorrecto");
    Persona personaMala = new Persona("Loli", 19, 'M', -1, 1.88);
    IO.println("Error. Se ha permitido crear una persona con peso incorrecto");
  } catch (IllegalArgumentException e) {
    IO.println("OK. Se ha impedido la creación de la persona con peso incorrecto");
  }
  // Intentamos crear una persona con altura incorrecta. Debe fallar con una
  // excepción
  try {
    IO.println("Intentando crear una persona con altura incorrecta");
    Persona personaMala = new Persona("Loli", 19, 'M', 77.7, -1);
    IO.println("Error. Se ha permitido crear una persona con altura incorrecta");
  } catch (IllegalArgumentException e) {
    IO.println("OK. Se ha impedido la creación de la persona con altura incorrecta");
  }
}
