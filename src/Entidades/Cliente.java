
package Entidades;

import java.time.LocalDate;
import java.util.ArrayList;


public class Cliente extends Persona {

    private String mail;
    private ArrayList<Reserva> reservas;
    
    
    public Cliente(String nombre, String dni, String mail) {
        super(nombre, dni);
        this.mail=mail;
        this.reservas=new ArrayList();
        
    }

    @Override
    protected void notificar(String notificacion) {
      
        String mensaje = this.mail+ " - Sr." + super.getNombre()+": ";
        
        mensaje+=notificacion;
        
        super.agregarNotificacion(mensaje);
        
    }

    public String getMail() {
        return mail;
    }
    
    
    public void realizarReserva(Hotel hotel ,Habitacion habitacion ,LocalDate inicio ,LocalDate fin)
    {
        //para hacer
        
        //if(habitacion.)
        
        boolean disponible= hotel.estaHabitacionDisponible(habitacion, inicio, fin);
        
        
        if(!disponible)
        {
            System.out.println("La habitacion "+habitacion.getNumero() + " no esta disponible");
            return;
        }
        
        Reserva reserva = new Reserva(this, habitacion, inicio, fin);
        
        this.reservas.add(reserva);
        
        
        for (Recepcionista recepcionista : hotel.getRecepcionistas()) {
            
            String notificacion= "Nueva reserva registrada por el cliente "+ super.toString();
            recepcionista.notificar(notificacion);
            
        }
        
        System.out.println("Reserva realizada pendiente de confirmacion para "+ super.toString());
        System.out.println("Habitacion: "+habitacion.getNumero());
    
    }
    

    public ArrayList<Reserva> getReservas() {
        return new ArrayList(this.reservas);
    }
    
    
    
    
    
    
    
    
}
