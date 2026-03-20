package autocar;

public class Main {

    public static void main(String[] args) {

        Inventario inventario = new Inventario(5);

        Vehiculo v1 = VehiculoFactory.crearVehiculo("auto", "ABC123", 300);
        Vehiculo v2 = VehiculoFactory.crearVehiculo("van", "DEF456", 250);

        inventario.agregar(v1);
        inventario.agregar(v2);

        inventario.ordenarPorAutonomia();
        inventario.mostrar();

        Contrato contrato = new Contrato.Builder("Juan", v1, "Premium")
                .agregarGPS()
                .agregarSeguro()
                .calcularPrecio(35)
                .build();

        contrato.mostrar();
    }
}