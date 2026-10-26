import paquete1.Fraccion;

void main() {
  // a) Solicita al usuario los datos necesarios para crear dos
  //    objetos de la clase paquete1.Fraccion.
  IO.println("Primera fracción: ");
  int numerador1 = Integer.parseInt(IO.readln("Introduce el numerador: "));
  int denominador1 = Integer.parseInt(IO.readln("Introduce el denominador: "));
  
  
  IO.println();
  IO.println("--------------------------------------------------------------------------------------------------");
  IO.println();
  
  
  IO.println("Segunda fracción: ");
  int numerador2 = Integer.parseInt(IO.readln("Introduce el numerador: "));
  int denominador2 = Integer.parseInt(IO.readln("Introduce el denominador: "));
  
  // Creo las 2 fracciones
  Fraccion fraccion1 = new Fraccion(numerador1, denominador1);
  Fraccion fraccion2 = new Fraccion(numerador2, denominador2);
  
  IO.println();
  IO.println("--------------------------------------------------------------------------------------------------");
  IO.println();
  
  // b) Realiza la suma, resta, producto y división de las dos fracciones
  //    anteriores y muestra los resultados por pantalla
  
  // Suma
  Fraccion suma = fraccion1.suma(fraccion2);
  IO.println("Suma: " + suma.getNumerador() + " / " + suma.getDenominador());
  
  // Resta
  Fraccion resta = fraccion1.resta(fraccion2);
  IO.println("Resta: " + resta.getNumerador() + " / " + resta.getDenominador());
  
  // Producto
  Fraccion producto = fraccion1.producto(fraccion2);
  IO.println("Producto: " + producto.getNumerador() + " / " + producto.getDenominador());
  
  // Division
  Fraccion division = fraccion1.division(fraccion2);
  IO.println("División: " + division.getNumerador() + " / " + division.getDenominador());

  IO.println();
  IO.println("--------------------------------------------------------------------------------------------------");
  IO.println();
  
  
  // c) Utiliza uno o más objetos de la clase paquete2.Fraccion para simplificar los
  //    resultados obtenidos en el paso b e imprímelos por pantalla.
  
  // Suma simplificada
  paquete2.Fraccion sumaSimp = new paquete2.Fraccion(suma.getNumerador(), suma.getDenominador()).simplifica();
  IO.println("Suma simplificada: " + sumaSimp.getNum() + " / " + sumaSimp.getDen());
  
  // Resta simplificada
  paquete2.Fraccion restaSimp = new paquete2.Fraccion(resta.getNumerador(), resta.getDenominador()).simplifica();
  IO.println("Resta simplificada: " + restaSimp.getNum() + " / " + restaSimp.getDen());
  
  // Producto simplificado
  paquete2.Fraccion productoSimp = new paquete2.Fraccion(producto.getNumerador(), producto.getDenominador()).simplifica();
  IO.println("Producto simplificado: " + productoSimp.getNum() + " / " + productoSimp.getDen());
  
  // División simplificada
  paquete2.Fraccion divisionSimp = new paquete2.Fraccion(division.getNumerador(), division.getDenominador()).simplifica();
  IO.println("División simplificada: " + divisionSimp.getNum() + " / " + divisionSimp.getDen());

}