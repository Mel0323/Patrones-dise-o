package autocar;

public class Contrato {

    private String cliente;
    private Vehiculo vehiculo;
    private String plan;
    private boolean gps;
    private boolean seguro;
    private boolean cargador;
    private double precio;

    private Contrato() {}

    public void mostrar() {
        System.out.println("Cliente: " + cliente);
        System.out.println("Vehículo: " + vehiculo.getPlaca());
        System.out.println("Plan: " + plan);
        System.out.println("GPS: " + gps);
        System.out.println("Seguro: " + seguro);
        System.out.println("Cargador: " + cargador);
        System.out.println("Precio: " + precio);
    }

    public static class Builder {

        private Contrato contrato;

        public Builder(String cliente, Vehiculo vehiculo, String plan) {
            contrato = new Contrato();
            contrato.cliente = cliente;
            contrato.vehiculo = vehiculo;
            contrato.plan = plan;
        }

        public Builder agregarGPS() {
            contrato.gps = true;
            return this;
        }

        public Builder agregarSeguro() {
            contrato.seguro = true;
            return this;
        }

        public Builder agregarCargador() {
            contrato.cargador = true;
            return this;
        }

        public Builder calcularPrecio(int dias) {
            contrato.precio = dias * 50;
            if (dias > 30) {
                contrato.precio *= 0.9;
            }
            return this;
        }

        public Contrato build() {
            if (contrato.cliente == null || contrato.vehiculo == null) {
                throw new IllegalStateException("Faltan datos");
            }
            return contrato;
        }
    }
}