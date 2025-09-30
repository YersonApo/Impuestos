import java.util.ArrayList;
import java.util.List;

public class BaseDatosVehiculo {
    private List<Vehiculo> vehiculos = new ArrayList<>();

    public BaseDatosVehiculo() {
        vehiculos.add(new Vehiculo("Ford", "Taurus", 2018, 45000000));
        vehiculos.add(new Vehiculo("Toyota", "Corolla", 2020, 60000000));
        vehiculos.add(new Vehiculo("Chevrolet", "Spark", 2016, 18000000));
        vehiculos.add(new Vehiculo("Nissan", "Sentra", 2019, 52000000));
        vehiculos.add(new Vehiculo("Kia", "Picanto", 2017, 25000000));
    }

    public List<Vehiculo> buscar(String marca, String linea, Integer anio) {
        List<Vehiculo> resultado = new ArrayList<>();
        for (Vehiculo v : vehiculos) {
            boolean coincide = true;
            if (marca != null && !marca.trim().isEmpty())
                coincide &= v.getMarca().equalsIgnoreCase(marca.trim());
            if (linea != null && !linea.trim().isEmpty())
                coincide &= v.getLinea().equalsIgnoreCase(linea.trim());
            if (anio != null)
                coincide &= v.getAnio() == anio;
            if (coincide) resultado.add(v);
        }
        return resultado;
    }
}
