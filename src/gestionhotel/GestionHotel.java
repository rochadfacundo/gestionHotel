
package gestionhotel;

import Entidades.Cliente;
import Entidades.Habitacion;
import Entidades.Hotel;
import Entidades.Recepcionista;
import Entidades.Reserva;
import Entidades.TipoHabitacion;
import java.time.LocalDate;


public class GestionHotel {

  
    public static void main(String[] args) {
        Hotel hotel = new Hotel("Hotel Central", "Av. Siempre Viva 123");

        // Agregar habitaciones
        Habitacion h101 = new Habitacion(101, TipoHabitacion.SIMPLE, 25000);
        Habitacion h102 = new Habitacion(102, TipoHabitacion.DOBLE, 42000);
        hotel.agregarHabitacion(h101);
        hotel.agregarHabitacion(h102);

        // Agregar recepcionistas
        Recepcionista r1 = new Recepcionista("R-001", "Ana", "30111222");
        Recepcionista r2 = new Recepcionista("R-002", "Luis", "30222333");

        hotel.agregarRecepcionista(r1);
        hotel.agregarRecepcionista(r2);

        // Crear clientes
        Cliente c1 = new Cliente("María", "40111222", "maria@mail.com");
        Cliente c2 = new Cliente("Juan", "40222333", "juan@mail.com");
        Cliente c3 = new Cliente("Sofia", "40333444", "sofia@mail.com");
        Cliente c4 = new Cliente("Pedro", "40444555", "pedro@mail.com");

        // Fechas base
        LocalDate d1 = LocalDate.of(2025, 10, 1);
        LocalDate d2 = LocalDate.of(2025, 10, 5);
        LocalDate d3 = LocalDate.of(2025, 10, 6);
        LocalDate d4 = LocalDate.of(2025, 10, 10);
        LocalDate dSolapaIni = LocalDate.of(2025, 10, 4);
        LocalDate dSolapaFin = LocalDate.of(2025, 10, 7);

        System.out.println("\n=== Escenario A: Cliente 1 ===");
        c1.realizarReserva(hotel, h101, d1, d2);         // válida
        // Confirmar por recepcionista 1
        
        
        Reserva rC1 = c1.getReservas().get(0);
        r1.confirmarReserva(rC1, hotel);

        System.out.println("\n=== Escenario B: Cliente 2 ===");
        c2.realizarReserva(hotel, h101, d3, d4);         // misma hab, fechas posteriores NO solapadas
        Reserva rC2 = c2.getReservas().get(0);
        r2.confirmarReserva(rC2, hotel);

        System.out.println("\n=== Escenario C: Cliente 3 ===");
        c3.realizarReserva(hotel, h101, dSolapaIni, dSolapaFin); // se solapa con C1/C2 confirmado -> error esperado

        System.out.println("\n=== Escenario D: Cliente 4 ===");
        // Intentar reservar una habitación sin disponibilidad (p.ej., misma ventana que C2)
        c4.realizarReserva(hotel, h101, d3, d4); // debe fallar por no disponibilidad

        // Mostrar notificaciones
        System.out.println("\n=== Notificaciones de Clientes ===");
        imprimirNotificacionesCliente(c1);
        imprimirNotificacionesCliente(c2);
        imprimirNotificacionesCliente(c3);
        imprimirNotificacionesCliente(c4);

        System.out.println("\n=== Notificaciones de Recepcionistas ===");
        imprimirNotificacionesRecep(r1);
        imprimirNotificacionesRecep(r2);

        // Mostrar reservas confirmadas del hotel
        System.out.println("\n=== Reservas confirmadas en el hotel ===");
        for (Reserva r : hotel.getReservasTotales()) {
            System.out.println(r);
        }
    }
    
        private static void imprimirNotificacionesCliente(Cliente c) {
        System.out.println("- " + c.getNombre());
        if (c.getNotificaciones().isEmpty()) {
            System.out.println("  (sin notificaciones)");
        } else {
            c.getNotificaciones().forEach(n -> System.out.println("  • " + n));
        }
    }

    private static void imprimirNotificacionesRecep(Recepcionista r) {
        System.out.println("- " + r.getNombre() + " (legajo " + r.getLegajo() + "):");
        if (r.getNotificaciones().isEmpty()) {
            System.out.println("  (sin notificaciones)");
        } else {
            r.getNotificaciones().forEach(n -> System.out.println("  • " + n));
        }
    }
    
}
