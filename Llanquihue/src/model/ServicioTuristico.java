package model;

public class ServicioTuristico {

protected String nombre;
protected int Duracion_Paseo;

    public ServicioTuristico(String nombre, int duracion_Paseo) {
        this.nombre = nombre;
        Duracion_Paseo = duracion_Paseo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getDuracion_Paseo() {
        return Duracion_Paseo;
    }

    @Override
    public String toString() {
        return "ServicioTuristico{" +
                "nombre='" + nombre + '\'' +
                ", Duracion_Paseo=" + Duracion_Paseo +
                '}';
    }

    public void setDuracion_Paseo(int duracion_Paseo) {
        Duracion_Paseo = duracion_Paseo;



    }

    public ServicioTuristico() {


    }
}


