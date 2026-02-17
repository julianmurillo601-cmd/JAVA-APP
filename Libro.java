public class Libro {

    public String nombres;
    public String editorial;
    public String FechaPublicación;
    public int precio;

    public Libro(String nombres, String editorial, String FechaPublicación, int precio) {
        this.nombres = nombres;
        this.editorial = editorial;
        this.FechaPublicación = FechaPublicación;
        this.precio = precio;
    }

    public void mostrarInformacion() {
        System.out.println("Nombre: " + nombres);
        System.out.println("Editorial: " + editorial);
        System.out.println("Publicación: " + FechaPublicación);
        System.out.println("Precio: " + precio);
    }
}
