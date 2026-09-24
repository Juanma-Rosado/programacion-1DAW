// Se muestra 2560 ya que al poner un 0 delante se lo toma como un nº octal
void main() {
  IO.println(05000);

// El punto se convierte en un 0 en la ejecución se muestra 0.576 (y asi no se convierte en octal)
  IO.println(.576);

// Aparece esto en la ejecución 0.0043
  IO.println(4.3e-3);

// Espacio en blanco (también se puede hacer con " ")
  IO.println(' ');

// Cadena de caracteres con las líneas que quieras
  IO.println("""
      hola
      que tal
      como estas
      """);

// true/false de otro color porq es propio de java
  IO.println(true);

// Caracter U en hexadecimal (Imprime "U")
  IO.println('\u0055');

// Imprime Hola "caracola"
  IO.println("Hola \"caracola\"");

// Imprime 1 barra \
  IO.println('\\');

// Cadena de caracteres de números (por ej. imprimir un numero de teléfono)
  IO.println("66644433");
}

