package guiado;

public class Main {
    public static void main(String[] args) {
        Dispositivo servidor = new Dispositivo();
        Dispositivo router = new Dispositivo();

        servidor.nombre = "Servidor Alpha";
        servidor.tipo = "Computo";
        servidor.activo = true;

        router.nombre = "Router Principal";
        router.tipo = "Red";
        router.activo = false;

        servidor.mostrarInformacion();
        servidor.mostrarEstado();

        router.mostrarInformacion();
        router.mostrarEstado();

        servidor.cambiarEstado();

        servidor.mostrarInformacion();
        servidor.mostrarEstado();

        router.mostrarInformacion();
        router.mostrarEstado();
    }
}
