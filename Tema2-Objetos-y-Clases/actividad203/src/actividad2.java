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
  
  // Imprimimos los datos de cada persona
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
  
  // Imprimimos true o false si las variables apuntan al mismo objeto
  boolean apuntanAlMismoObjeto = persona1 == persona2;
  IO.println("Apuntan al mismo objeto: " + apuntanAlMismoObjeto);
  
  
}