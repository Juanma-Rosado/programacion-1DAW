void main() {
  // Imprimimos la cabecera
  IO.println("PROGRAMA CALCULADORA BÁSICA");

  // Solicitamos la operación a realizar y la pasamos a mayúscula
  String operacion = IO.readln("Introduce la operación a realizar (S para suma, R para resta, P para producto y D para división): ").toUpperCase();

  // Comprobamos que la operación es válida
  if (operacion.equals("S") || operacion.equals("R") || operacion.equals("P") || operacion.equals("D")) {

    // Solicitamos los operandos (una sola vez)
    double operando1 = Double.parseDouble(IO.readln("Introduce el primer operando: "));
    double operando2 = Double.parseDouble(IO.readln("Introduce el segundo operando: "));

    // Variables que se asignan en cada rama
    double resultado;
    String verbo;

    // Elegimos el cálculo
    if (operacion.equals("S")) {
      resultado = operando1 + operando2;
      verbo = "sumar";
    } else if (operacion.equals("R")) {
      resultado = operando1 - operando2;
      verbo = "restar";
    } else if (operacion.equals("P")) {
      resultado = operando1 * operando2;
      verbo = "multiplicar";
    } else {
      // Si es válida y no es S, R ni P, solo puede ser D
      resultado = operando1 / operando2;
      verbo = "dividir";
    }

    // Imprimimos el resultado
    IO.println("El resultado de " + verbo + " " + operando1 + " y " + operando2 + " vale " + resultado);

  } else {
    IO.println("Error. Introduce una operación válida");
  }


  
  
  
  
  

  
  
  
  
  
  
  
  /* Programa con switch
  // Imprimimos la cabecera
  IO.println("PROGRAMA CALCULADORA BÁSICA");
  
  // Solicitamos la operación a realizar
  String operacion = IO.readln("Introduce la operación a realizar (S para suma, R para resta, P para producto y D para división: ").toUpperCase();
  
  // Comprobamos que la operación es valida
  if (operacion.equals("S") || operacion.equals("R") || operacion.equals("P") || operacion.equals("D")) {
    // Solicitamos los operandos
    double operando1 = Double.parseDouble(IO.readln("Introduce el primer operando: "));
    double operando2 = Double.parseDouble(IO.readln("Introduce el segundo operando: "));
    
    // Inicializamos las variables
    double resultado = 0;
    String verbo = null;
    
    switch (operacion) {
      case "S":
        resultado = operando1 + operando2;
        verbo = "sumar";
        break;
      case "R":
        resultado = operando1 - operando2;
        verbo = "restar";
        break;
      case "P":
        resultado = operando1 * operando2;
        verbo = "multiplicar";
        break;
      case "D":
        resultado = operando1 / operando2;
        verbo = "dividir";
        break;
      default:
        IO.println("Error. Operación no válida");
        break;
    }
    
    // Imprimimos el resultado
    IO.println("El resultado de " + verbo + " " + operando1 + " y " + operando2 + " vale " + resultado);
    
  } else {
    IO.println("Error. Introduce una operación valida");
  }
  */
}