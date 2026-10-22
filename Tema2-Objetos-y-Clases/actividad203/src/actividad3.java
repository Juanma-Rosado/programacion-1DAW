void main() {
  // Creo 2 personas
  Persona persona1 = new Persona();
  Persona persona2 = new Persona();
  
  // Asignamos los datos a cada persona
  persona1.edad = 25;
  persona1.numeroHijos = 0;
  persona1.peso = 75.4;
  
  persona2.edad = 65;
  persona2.numeroHijos = 3;
  persona2.peso = 65;
  
  // Imprimimos los datos de la persona1 y persona2
  IO.println("Datos persona 1:");
  IO.println("Edad: " + persona1.edad + " años");
  IO.println("Numero hijos: " + persona1.numeroHijos);
  IO.println("Peso: " + persona1.peso + " kg");
  
  IO.println();
  
  IO.println("Datos persona 2:");
  IO.println("Edad: " + persona2.edad + " años");
  IO.println("Numero hijos: " + persona2.numeroHijos);
  IO.println("Peso: " + persona2.peso + " kg");
  
  IO.println();
  
  // Imprimimos true o false si la persona1 y persona2 apuntan al mismo objeto
  boolean apuntanAlMismoObjeto = persona1 == persona2;
  IO.println("Apuntan al mismo objeto: " + apuntanAlMismoObjeto);
  IO.println();
  
  // Creo la persona3
  Persona persona3 = new Persona();
  
  // Asignamos los datos a la persona 3
  persona3.edad = 33;
  persona3.numeroHijos = 1;
  persona3.peso = 80.43;
  
  // Creamos la persona4
  Persona persona4 = persona3;
  
  // Le asignamos el peso
  persona4.peso = 79.65;
  
  // Imprimimos los datos de la persona3 y persona4
  IO.println("Datos persona 3:");
  IO.println("Edad: " + persona3.edad + " años");
  IO.println("Numero hijos: " + persona3.numeroHijos);
  IO.println("Peso: " + persona3.peso + " kg");
  
  IO.println();
  
  IO.println("Datos persona 4:");
  IO.println("Edad: " + persona4.edad + " años");
  IO.println("Numero hijos: " + persona4.numeroHijos);
  IO.println("Peso: " + persona4.peso + " kg");
  
  IO.println();
  
  // Imprimimos true o false si la persona3 y persona4 apuntan al mismo objeto
  boolean apuntanAlMismoObjeto2 = persona3 == persona4;
  IO.println("Apuntan al mismo objeto: " + apuntanAlMismoObjeto2);
  IO.println();
  
  // Imprimimos la explicación
  IO.println("""
      La persona3 y persona4 muestran 33 años, 1 hijo y 79,65 kg.

      persona3 = persona4 no crea un objeto nuevo, solo copia la referencia.
      persona3 y persona4 son dos nombres para el mismo objeto, así que el cambio de peso hecho a través de persona4 se ve también desde persona3.

      Se muestra true, porque ambas variables referencian el mismo objeto.
      """);
}