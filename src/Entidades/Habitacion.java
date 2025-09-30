
package Entidades;

import java.util.Objects;


public class Habitacion {
    
    
   
    private int numero;
    private TipoHabitacion tipo;
    private double precioPorNoche;
    
    
    
    public Habitacion(int numero, TipoHabitacion tipo, double recioPorNoche ){
    
        this.numero=numero;
        this.tipo=tipo;
        this.precioPorNoche=recioPorNoche;
        
    }

    @Override
    public int hashCode() {
        int hash = 3;
        hash = 73 * hash + this.numero;
        hash = 73 * hash + Objects.hashCode(this.tipo);
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Habitacion other = (Habitacion) obj;
        if (this.numero != other.numero) {
            return false;
        }
        return this.tipo == other.tipo;
    }
    
    

    public int getNumero() {
        return numero;
    }

    public TipoHabitacion getTipo() {
        return tipo;
    }

    public double getPrecioPorNoche() {
        return precioPorNoche;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Habitacion{");
        sb.append("numero=").append(numero);
        sb.append(", tipo=").append(tipo);
        sb.append(", precioPorNoche=").append(precioPorNoche);
        sb.append('}');
        return sb.toString();
    }
    
    
    
    
    
}
