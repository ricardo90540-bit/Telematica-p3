
package pit2027;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;

import java.time.LocalDate;
import java.util.ArrayList;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import org.junit.Test;

public class GestorAlquileresAppTest {

    @Test
    public void obtieneVehiculosPorTipo() {
        GestorAlquileresApp gestor = new GestorAlquileresApp();

        ArrayList<Vehiculo> vehiculos = gestor.obtenerVehiculos("Turismo");

        assertEquals(3, vehiculos.size());
        for (Vehiculo vehiculo : vehiculos) {
            assertEquals("Turismo", vehiculo.getTipo());
        }
    }

    @Test
    public void obtieneVehiculosPorTipoYCategoria() {
        GestorAlquileresApp gestor = new GestorAlquileresApp();

        ArrayList<Vehiculo> vehiculos =
                gestor.obtenerVehiculos("Motocicleta", Categoria.SUPERIOR);

        assertEquals(1, vehiculos.size());
        assertEquals("MSA2021", vehiculos.get(0).getMatricula());
        assertEquals(Categoria.SUPERIOR, vehiculos.get(0).getCategoria());
    }

    @Test
    public void agregaYObtieneTodosLosAlquileres() {
        GestorAlquileresApp gestor = new GestorAlquileresApp();
        Cliente cliente = new Cliente("Cliente de prueba", "999");
        Vehiculo vehiculo = gestor.obtenerVehiculos("Turismo", Categoria.NORMAL).get(0);
        Alquiler alquiler = crearAlquiler(vehiculo, cliente);

        gestor.agregarAlquiler(alquiler);

        assertSame(alquiler, gestor.obtenerAlquileres().get(0));
    }

    @Test
    public void obtieneAlquileresPorCliente() {
        GestorAlquileresApp gestor = new GestorAlquileresApp();
        Cliente cliente = new Cliente("Cliente de prueba", "999");
        Vehiculo vehiculo = gestor.obtenerVehiculos("Turismo", Categoria.NORMAL).get(0);
        Alquiler alquiler = crearAlquiler(vehiculo, cliente);
        gestor.agregarAlquiler(alquiler);

        ArrayList<Alquiler> alquileres = gestor.obtenerAlquileres(cliente);

        assertEquals(1, alquileres.size());
        assertSame(alquiler, alquileres.get(0));
    }

    @Test
    public void obtieneAlquileresPorVehiculo() {
        GestorAlquileresApp gestor = new GestorAlquileresApp();
        Cliente cliente = new Cliente("Cliente de prueba", "999");
        Vehiculo vehiculo = gestor.obtenerVehiculos("Turismo", Categoria.NORMAL).get(0);
        Alquiler alquiler = crearAlquiler(vehiculo, cliente);
        gestor.agregarAlquiler(alquiler);

        ArrayList<Alquiler> alquileres = gestor.obtenerAlquileres(vehiculo);

        assertEquals(1, alquileres.size());
        assertSame(alquiler, alquileres.get(0));
    }

    // RF-01

    @Test
    public void agregaVariosAlquileres() {
        GestorAlquileresApp gestor = new GestorAlquileresApp();
        Cliente cliente = new Cliente("Cliente de prueba", "999");
        Vehiculo vehiculo = gestor.obtenerVehiculos("Turismo").get(0);

        gestor.agregarAlquiler(crearAlquiler(vehiculo, cliente));
        gestor.agregarAlquiler(crearAlquiler(vehiculo, cliente));

        assertEquals(2, gestor.obtenerAlquileres().size());
    }

    @Test
    public void permiteMasDeMilAlquileres() {
        GestorAlquileresApp gestor = new GestorAlquileresApp();
        Cliente cliente = new Cliente("Cliente de prueba", "999");
        Vehiculo vehiculo = gestor.obtenerVehiculos("Turismo").get(0);

        for (int i = 0; i < 1001; i++) {
            gestor.agregarAlquiler(crearAlquiler(vehiculo, cliente));
        }

        assertEquals(1001, gestor.obtenerAlquileres().size());
    }

    // RF-03

    @Test
    public void filtraPorClienteTipoYFechas() {
        GestorAlquileresApp gestor = new GestorAlquileresApp();
        Cliente cliente = new Cliente("Cliente de prueba", "999");
        Vehiculo turismo = gestor.obtenerVehiculos("Turismo").get(0);
        Vehiculo moto = gestor.obtenerVehiculos("Motocicleta").get(0);

        gestor.agregarAlquiler(crearAlquiler(turismo, cliente));
        gestor.agregarAlquiler(crearAlquiler(moto, cliente));

        assertEquals(2, gestor.FiltrarPorCliente(cliente).size());
        assertEquals(1, gestor.FiltrarPorTipoDeVehiculo("Turismo").size());

        assertEquals(2, gestor.FiltrarPorFechaInicio(
                LocalDate.of(2026, 9, 20),
                LocalDate.of(2026, 9, 22)).size());

        assertEquals(1, gestor.FiltrarPorClienteTipo(cliente, "Turismo").size());

        assertEquals(2, gestor.FiltrarPorClienteFechas(
                cliente,
                LocalDate.of(2026, 9, 20),
                LocalDate.of(2026, 9, 22)).size());

        assertEquals(1, gestor.FiltrarPorTipoFechas(
                "Turismo",
                LocalDate.of(2026, 9, 20),
                LocalDate.of(2026, 9, 22)).size());
    }

    @Test
    public void filtrosIncluyenLasFechasLimite() {
        GestorAlquileresApp gestor = new GestorAlquileresApp();
        Cliente cliente = new Cliente("Cliente de prueba", "999");
        Vehiculo vehiculo = gestor.obtenerVehiculos("Turismo").get(0);

        gestor.agregarAlquiler(crearAlquiler(vehiculo, cliente));

        assertEquals(1, gestor.FiltrarPorFechaInicio(
                LocalDate.of(2026, 9, 20),
                LocalDate.of(2026, 9, 20)).size());
    }

    @Test
    public void filtrosDevuelvenListaVaciaSinCoincidencias() {
        GestorAlquileresApp gestor = new GestorAlquileresApp();

        assertTrue(gestor.FiltrarPorTipoDeVehiculo("Turismo").isEmpty());
    }

    // RF-04

    @Test
    public void ordenaAlquileresPorFechaSinModificarOriginal() {
        GestorAlquileresApp gestor = new GestorAlquileresApp();
        Cliente cliente = new Cliente("Cliente de prueba", "999");
        Vehiculo vehiculo = gestor.obtenerVehiculos("Turismo").get(0);

        Alquiler segundo = new Alquiler(vehiculo, cliente,
                LocalDate.of(2026, 9, 22), LocalDate.of(2026, 9, 24));

        Alquiler primero = new Alquiler(vehiculo, cliente,
                LocalDate.of(2026, 9, 20), LocalDate.of(2026, 9, 21));

        gestor.agregarAlquiler(segundo);
        gestor.agregarAlquiler(primero);

        ArrayList<Alquiler> ordenados = gestor.OrdenDefecha();

        assertSame(primero, ordenados.get(0));
        assertSame(segundo, ordenados.get(1));

        assertSame(segundo, gestor.obtenerAlquileres().get(0));
    }

    // RF-05

    @Test
    public void muestraRecuentoTotalYPorTipo() {
        GestorAlquileresApp gestor = new GestorAlquileresApp();
        Cliente cliente = new Cliente("Cliente de prueba", "999");
        Vehiculo turismo = gestor.obtenerVehiculos("Turismo").get(0);
        Vehiculo moto = gestor.obtenerVehiculos("Motocicleta").get(0);

        gestor.agregarAlquiler(crearAlquiler(turismo, cliente));
        gestor.agregarAlquiler(crearAlquiler(turismo, cliente));
        gestor.agregarAlquiler(crearAlquiler(moto, cliente));

        ByteArrayOutputStream salida = new ByteArrayOutputStream();
        PrintStream salidaOriginal = System.out;

        try {
            System.setOut(new PrintStream(salida));
            gestor.totalAlquileres_Map();
        } finally {
            System.setOut(salidaOriginal);
        }

        String resultado = salida.toString();

        assertTrue(resultado.contains("Total de alquileres: 3"));
        assertTrue(resultado.contains("Turismo: 2"));
        assertTrue(resultado.contains("Motocicleta: 1"));
    }

    private Alquiler crearAlquiler(Vehiculo vehiculo, Cliente cliente) {
        return new Alquiler(vehiculo, cliente,
                LocalDate.of(2026, 9, 20), LocalDate.of(2026, 9, 22));
    }
}
