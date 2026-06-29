package model;

public class Excursion extends ServicioTuristico {


public String Lugar_Historico;

    public Excursion(String nombre, int duracion_Paseo, String lugar_Historico) {
        super(nombre, duracion_Paseo);
        Lugar_Historico = lugar_Historico;
    }

    public String getLugar_Historico() {
        return Lugar_Historico;
    }

    public void setLugar_Historico(String lugar_Historico) {
        Lugar_Historico = lugar_Historico;
    }

    @Override
    public String toString() {
        return "Excursion{" +
                "Lugar_Historico='" + Lugar_Historico + '\'' +
                ", nombre='" + nombre + '\'' +
                ", Duracion_Paseo=" + Duracion_Paseo +
                '}';
    }

    public Excursion(String lugar_Historico) {
        Lugar_Historico = lugar_Historico;




    }
}

