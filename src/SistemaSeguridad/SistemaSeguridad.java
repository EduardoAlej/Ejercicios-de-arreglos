package SistemaSeguridad;

public class SistemaSeguridad
{
    private String nombreSistema;
    private int intentosFallidos;

    public SistemaSeguridad(String nombreSistema) {
        this.nombreSistema = nombreSistema;
        this.intentosFallidos = 0;
    }

    public String getNombreSistema() {
        return nombreSistema;
    }

    public int getIntentosFallidos() {
        return intentosFallidos;
    }

    public void setNombreSistema(String nombreSistema) {
        this.nombreSistema = nombreSistema;
    }

    public void registrarIntentoFallido() {
        intentosFallidos++;
    }

    public void reiniciarContador() {
        intentosFallidos = 0;
    }

    public String mostrarEstado() {
        if (intentosFallidos >= 3) {
            return "SISTEMA BLOQUEADO";
        } else {
            return "Sistema activo";
        }
    }
}