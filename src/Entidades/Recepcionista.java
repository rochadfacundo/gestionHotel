
package Entidades;

import java.time.LocalDate;

public class Recepcionista extends Persona {
    
    String legajo;
    
    

    public Recepcionista(String legajo, String nombre, String dni) {
        super(nombre, dni);
        this.legajo = legajo;
    }

    @Override
    protected void notificar(String notificacion) {
        
        
        String mensaje = "Legajo Nro "+this.legajo+ " - Sr." + super.getNombre()+": ";
        
        mensaje+=notificacion;
        
        this.agregarNotificacion(mensaje);
       
    }

    public String getLegajo() {
        return legajo;
    }
    
    public void confirmarReserva(Reserva reserva ,Hotel hotel ){
    
        
        if(reserva.isConfirmada()){
        
            System.out.println("Reserva confirmada");
            return;
        }
        
        
        boolean disponible= hotel.estaHabitacionDisponible(reserva.getHabitacion(), reserva.getFechaInicio(), reserva.getFechaFin());
        
        
        if(!disponible){
            
            System.out.println("La habitacion no esta disponible");
            return;
        }
        
        reserva.confirmar();
        
        hotel.agregarReserva(reserva);
        
        
        
        Cliente cliente= reserva.getCliente();
        Habitacion hab= reserva.getHabitacion();
        
        String mensaje= "Reserva confirmada para la habitación"+hab.getNumero() +" por el Sr."+ super.getNombre()
                +"\n precio:"+reserva.calcularTotal();
        cliente.notificar(mensaje);
    }
    
    
    
    
    
    
    
    
    
}
