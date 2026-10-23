void main() {
    Persona persona1 = new Persona();

    persona1.edad  = Integer.parseInt(IO.readln("Edad: "));
    persona1.numeroHijos = Integer.parseInt(IO.readln("Número de hijos: "));
    persona1.peso  = Double.parseDouble(IO.readln("Peso (kg): "));

    IO.println("Datos de la persona:");
    IO.println("Edad: " + persona1.edad + " años");
    IO.println("Hijos: " + persona1.numeroHijos);
    IO.println("Peso: " + persona1.peso + " kg");
}
