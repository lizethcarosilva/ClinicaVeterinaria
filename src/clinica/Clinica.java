package clinica;

public class Clinica implements Asegurable {

    private String nombre;
    private String direccion;
    private String numeroPoliza;

    public Clinica(String nombre, String direccion) {
        this.nombre = nombre;
        this.direccion = direccion;
        this.numeroPoliza = "POLIZA-CLINICA-" + nombre;
    }

    @Override
    public double calcularPrimaSeguro() {
        return 5000000;
    }

    @Override
    public String obtenerNumeroPoliza() {
        return numeroPoliza;
    }
}