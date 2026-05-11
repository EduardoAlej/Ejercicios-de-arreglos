package Agente;

public class Agente
{
    private String nombre;
    private int nivelEnergia;
    private String estado;

    public Agente(String nombre, int nivelEnergia, String estado) {
        this.nombre = nombre;
        setNivelEnergia(nivelEnergia);
        setEstado(estado);
    }

    public String getNombre() {
        return nombre;
    }

    public int getNivelEnergia() {
        return nivelEnergia;
    }

    public String getEstado() {
        return estado;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setNivelEnergia(int nivelEnergia) {
        if (nivelEnergia >= 0 && nivelEnergia <= 100) {
            this.nivelEnergia = nivelEnergia;
        } else {
            this.nivelEnergia = 50;
        }
    }

    public void setEstado(String estado) {
        if (estado.equals("activo") || estado.equals("inactivo")) {
            this.estado = estado;
        } else {
            this.estado = "inactivo";
        }
    }

    public String mostrarEstado() {
        return "Agente: " + nombre + " - Energía: " + nivelEnergia + " - Estado: " + estado;
    }
}