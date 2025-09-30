
package Entidades;

import java.util.ArrayList;
import javax.management.NotificationFilter;


public abstract class Persona {
    
    private String nombre;
    private String dni;
    private ArrayList notificaciones;
    
    
    public Persona()
    {
        this.notificaciones=new ArrayList();
    }
    
     public Persona( String nombre,String dni)
    {
        this();
        this.nombre=nombre;
        this.dni=dni;
    
    }
     
     
    protected abstract void notificar(String notificacion);
    
    protected void agregarNotificacion(String mensaje){
    
        
        this.notificaciones.add(mensaje);
    }

    public String getNombre() {
        return nombre;
    }

    public String getDni() {
        return dni;
    }

    public ArrayList getNotificaciones() {
        return new ArrayList(this.notificaciones);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Persona{");
        sb.append("nombre=").append(nombre);
        sb.append(", dni=").append(dni);
        sb.append(", notificaciones=").append(notificaciones);
        sb.append('}');
        return sb.toString();
    }
    
    
    
    
    
}
