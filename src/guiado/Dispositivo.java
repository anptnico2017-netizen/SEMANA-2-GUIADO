package guiado;

public class Dispositivo{
public String nombre;
String tipo;
public boolean activo;

public void mostrarInformacion() {
    System.out.println(nombre + " | " + tipo);
}

void mostrarEstado() {
    String estado = activo ? "Encendido" : "Apagado";
    System.out.println("Estado de " + nombre + ": " + estado);
}

public void cambiarEstado() {
    activo = !activo;
}
}
