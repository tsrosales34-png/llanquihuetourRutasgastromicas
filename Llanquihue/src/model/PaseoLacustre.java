package model;

public class PaseoLacustre extends ServicioTuristico{
private String Embarcacion;

    public PaseoLacustre(String nombre, int duracion_Paseo, String embarcacion) {
        super(nombre, duracion_Paseo);
        Embarcacion = embarcacion;
    }

    public String getEmbarcacion() {
        return Embarcacion;
    }

    public void setEmbarcacion(String embarcacion) {
        Embarcacion = embarcacion;
    }

    @Override
    public String toString() {
        return "PaseoLacustre{" +
                "Embarcacion='" + Embarcacion + '\'' +
                ", nombre='" + nombre + '\'' +
                ", Duracion_Paseo=" + Duracion_Paseo +
                '}';
    }

    public PaseoLacustre(String embarcacion) {
        Embarcacion = embarcacion;





    }
}

