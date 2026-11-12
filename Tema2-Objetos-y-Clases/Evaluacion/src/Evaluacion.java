import libreria.Punto;
import libreria.Rectangulo;
import libreria.Utilidades;
import java.lang.Math;

void main() {
  // Creamos las constantes
  final int POSICION_A_BUSCAR = 5;
  final String CADENA_A_BUSCAR = "hola";

  // Imprimimos la cabecera
  IO.println("EXAMEN DE JUAN MANUEL ROSADO TRUJILLO. EVALUACION UNIDAD 02");

  // Solicitamos las coordenadas X e Y de un punto
  double x = Double.parseDouble(IO.readln("Introduce la coordenada X del punto: "));
  double y = Double.parseDouble(IO.readln("Introduce la coordenada Y del punto: "));

  // Creamos un punto con las coordenadas introducidas en el apartado anterior
  Punto punto1 = new Punto(x, y);

  // Creamos otro punto sin especificar coordenadas
  Punto punto2 = new Punto();

  // Imprimimos la información de ambos
  IO.println("Punto 1: (" + punto1.x + ", " + punto1.y + ")");
  IO.println("Punto 2: (" + punto2.x + ", " + punto2.y + ")");

  // Calculamos y mostramos por pantalla la distancia entre los dos puntos
  IO.println("Distancia entre p1 y p2: " + punto1.distanciaA(punto2));

  // Solicitamos una anchura y una altura
  double anchura = Double.parseDouble(IO.readln("Introduce la anchura del rectángulo: "));
  double altura = Double.parseDouble(IO.readln("Introduce la altura del rectángulo: "));

  // Creamos un rectangulo con la esquina superior izquierda en el primer punto y la altura y anchura del paso anterior
  Rectangulo rectangulo1 = new Rectangulo(punto1, anchura, altura);

  // Creamos un segundo rectangulo sin especificar esquina ni dimensiones
  Rectangulo rectangulo2 = new Rectangulo();

  // Mostramos por pantalla la información de ambos rectángulos
  IO.println("Rectángulo 1: " + rectangulo1.toString());
  IO.println("Rectángulo 2: " + rectangulo2.toString());

  // Mostramos el area y perimetro del primer rectangulo
  IO.println("Área de r1: " + rectangulo1.area());
  IO.println("Perímetro de r1: " + rectangulo1.perimetro());

  // Mostramos por pantalla true si el primer rectangulo es un cuadrado o false si no lo es
  IO.println("¿r1 es cuadrado? " + rectangulo1.esCuadrado());

  // Mostramos el area y perimetro del segundo rectangulo
  IO.println("Área de r2: " + rectangulo2.area());
  IO.println("Perímetro de r2: " + rectangulo2.perimetro());

  // Mostramos por pantalla true si el segundo rectangulo es un cuadrado o false si no lo es
  IO.println("¿r2 es cuadrado? " + rectangulo2.esCuadrado());

  // Mostramos por pantalla el área del rectángulo que tenga mayor área
  IO.println("Mayor área: " + Utilidades.max(rectangulo1.area(), rectangulo2.area()));
  IO.println("Menor área: " + Utilidades.min(rectangulo1.area(), rectangulo2.area()));

  // Solicitamos un radio
  double radio = Double.parseDouble(IO.readln("Introduce el radio del círculo: "));

  // Mostramos el area y perimetro de un circulo con el radio del paso anterior
  IO.println("Área del círculo: " + Utilidades.areaCirculo(radio));
  IO.println("Perímetro del círculo: " + Utilidades.perimetroCirculo(radio));

  // Imprimimos la raiz cuadrada del area del primer rectangulo
  IO.println("Raíz cuadrada del área de r1: " + Math.sqrt(rectangulo1.area()));

  // Solicitamos un texto de más de 5 caracteres
  String texto = IO.readln("Introduce un texto (más largo de 5 caracteres, por favor): ");

  // Imprimimos la longitud del texto
  IO.println("Longitud del texto: " + texto.length());

  // Imprimimos true si contiene la palabra hola, false si no
  IO.println("¿Contiene 'hola'? " + texto.contains(CADENA_A_BUSCAR));

  // Imprimimos true si comienza por la palabra hola, false si no
  IO.println("¿Comienza por 'hola'? " + texto.startsWith(CADENA_A_BUSCAR));

  // Imprimimos la posicion dentro del texto de la palabra hola
  IO.println("Posición de 'hola': " + texto.indexOf(CADENA_A_BUSCAR));

  // Imprimimos el caracter que ocupa la quinta posicion en el texto
  IO.println("Carácter en la quinta posición: " + texto.charAt(POSICION_A_BUSCAR - 1));

  // Imprimimos el mismo texto todo en mayúsculas
  IO.println("Texto en mayúsculas: " + texto.toUpperCase());

  // Imprimimos los caracteres de la cadena situados despues de la quinta posición, incluyendo la quinta posición
  IO.println("Subcadena desde la quinta posición: " + texto.substring(POSICION_A_BUSCAR - 1));

  // Imprimimos el texto "FIN DE PROGRAMA"
  IO.println("FIN DE PROGRAMA");

}