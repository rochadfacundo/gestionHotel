
package Entidades;

import java.time.LocalDate;
import java.util.ArrayList;


public class Hotel {
    
    private String nombre;
    private String direccion;
    private ArrayList<Habitacion> habitaciones;
    private ArrayList<Recepcionista> recepcionistas;
    private ArrayList<Reserva> reservasTotales;
    
    public Hotel(){
    
        this.habitaciones=new ArrayList();
        this.recepcionistas=new ArrayList();
        this.reservasTotales=new ArrayList();
    }
    
    public Hotel(String nombre, String direccion){
    
        this();
        this.nombre=nombre;
        this.direccion=direccion;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDireccion() {
        return direccion;
    }

    public ArrayList<Habitacion> getHabitaciones() {
        return habitaciones;
    }

    public ArrayList<Recepcionista> getRecepcionistas() {
        return recepcionistas;
    }

    public ArrayList<Reserva> getReservasTotales() {
        return reservasTotales;
    }
    
    
    public void agregarHabitacion(Habitacion habitacion)
    {

        this.habitaciones.add(habitacion);
        
    }  
    
    public void agregarReserva(Reserva reserva)
    {

        this.reservasTotales.add(reserva);
        
    }  
    
    public void agregarRecepcionista(Recepcionista recepcionista)
    {

        this.recepcionistas.add(recepcionista);
        
    }            
    
    //primero a resolver
    public ArrayList buscarHabitacionesDisponibles(LocalDate inicio, LocalDate fin, TipoHabitacion tipo){
    
        
        ArrayList<Habitacion> habitacionesDisponibles= new ArrayList();
        
        for (Habitacion habitacion: this.habitaciones) {
            
            if(this.estaHabitacionDisponible(habitacion, inicio, fin))
            {
                habitacionesDisponibles.add(habitacion);
            }  
            
        }
      
        return habitacionesDisponibles;
    }
    
    
    public boolean estaHabitacionDisponible(Habitacion habitacion, LocalDate inicio, LocalDate fin){
    
        boolean estaDisponible=true;
        for (Reserva reserva : this.reservasTotales) {
            
            if(reserva.getHabitacion().equals(habitacion)){
            
                
                LocalDate inicioReserva = reserva.getFechaInicio();
                LocalDate finReserva = reserva.getFechaFin();
                LocalDate inicioSolicitud = inicio;
                LocalDate finSolicitud= fin;
                
                
                boolean seSolapan= inicioReserva.isBefore(finSolicitud) && inicioSolicitud.isBefore(finReserva);
                
                
                if(seSolapan){
                
                    estaDisponible=false;
                }
                
                
            }
            
        }
        return estaDisponible;
       
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Hotel{");
        sb.append("nombre=").append(nombre);
        sb.append(", direccion=").append(direccion);
        sb.append(", habitaciones=").append(habitaciones);
        sb.append(", recepcionistas=").append(recepcionistas);
        sb.append(", reservasTotales=").append(reservasTotales);
        sb.append('}');
        return sb.toString();
    }
    
    
    
    
    
    
}
