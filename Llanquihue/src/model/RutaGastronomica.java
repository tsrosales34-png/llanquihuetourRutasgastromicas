package model;

public class RutaGastronomica extends ServicioTuristico {
private int numero_de_paradas;

    public RutaGastronomica(String nombre, int duracion_Paseo, int numero_de_paradas) {
        super(nombre, duracion_Paseo);
        this.numero_de_paradas = numero_de_paradas;
    }

    public int getNumero_de_paradas() {
        return numero_de_paradas;
    }

    public void setNumero_de_paradas(int numero_de_paradas) {
        this.numero_de_paradas = numero_de_paradas;
    }

    @Override
    public String toString() {
        return "RutaGastronomica{" +
                "numero_de_paradas=" + numero_de_paradas +
                ", nombre='" + nombre + '\'' +
                ", Duracion_Paseo=" + Duracion_Paseo +
                '}';
    }

    public RutaGastronomica(int numero_de_paradas) {
        this.numero_de_paradas = numero_de_paradas;




    }
}









