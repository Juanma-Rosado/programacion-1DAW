import java.util.Random;
import prog.unidad02.figuras.Circulo;

void main() {
  // Imprimimos la cabecera
  IO.println("EXAMEN DE Juanma Rosado. MANIPULACIÓN DE CÍRCULOS");
  
  // Solicitamos el limite minimo y maximo
  double limiteMin = Double.parseDouble(IO.readln("Introduzca el límite mínimo de los posibles valores del radio del círculo: "));
  double limiteMax = Double.parseDouble(IO.readln("Introduzca el límite máximo de los posibles valores del radio (debería ser mayor que el anterior): "));
  
  // Calculamos la longitud del radio
  Random aleatorio = new Random();
  double radio = aleatorio.nextDouble(limiteMin, limiteMax); 
  
  // Imprimimos la longitud del radio obtenida
  IO.println("La longitud del radio obtenida al azar es de: " + radio);
  
  // Instanciamos la clase Circulo
  Circulo circulo = new Circulo(radio);
  
  // Calculamos el area y el perimetro del circulo
  String areaYPerimetro = circulo.getAreaYPerimetro();
  
  // Hacemos que el formato sea limpio y imprimimos
  int separador = areaYPerimetro.indexOf(":");
  String area = areaYPerimetro.substring(0, separador);
  String perimetro = areaYPerimetro.substring(separador + 1);
  
  IO.println("El área del círculo vale " + area + " y el perímetro vale " + perimetro);
  
  // Solicitamos un valor real de escala
  double escala = Double.parseDouble(IO.readln("Introduzca el factor real positivo por el que quiere ampliar (mayor que 1) o reducir (menor que 1) el círculo: "));
  
  // Escalamos el circulo
  circulo.escala(escala);
  
  //Calculamos el area y el perimetro del circulo
  String areaYPerimetroEscalado = circulo.getAreaYPerimetro();
 
  // Hacemos que el formato sea limpio y imprimimos
  int separadorEscalado = areaYPerimetroEscalado.indexOf(":");
  String areaEscalado = areaYPerimetroEscalado.substring(0, separadorEscalado);
  String perimetroEscalado = areaYPerimetroEscalado.substring(separadorEscalado + 1);
 
  IO.println("Después del escalado, el área del círculo vale " + areaEscalado + " y el perímetro " + perimetroEscalado);
  
  // Sumamos el area y el perimetro e imprimimos
  double areaEscaladoDouble = Double.parseDouble(areaEscalado);
  double areaPerimetroDouble = Double.parseDouble(perimetroEscalado);
  
  double sumaAreaYPerimetroEscalado = areaEscaladoDouble + areaPerimetroDouble;
  
  IO.println("La suma de área y perímetro es " + sumaAreaYPerimetroEscalado);
  
}