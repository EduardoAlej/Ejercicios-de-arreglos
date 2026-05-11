package LuzInteligente;

public class LuzInteligente
{
    private String idLuz;
    private int nivelBrillo;
    private boolean encendida;

    public LuzInteligente(String idLuz) {
        this.idLuz = idLuz;
        this.nivelBrillo = 0;
        this.encendida = false;
    }

    public String getIdLuz() {
        return idLuz;
    }

    public int getNivelBrillo() {
        return nivelBrillo;
    }

    public boolean isEncendida() {
        return encendida;
    }

    public void setIdLuz(String idLuz) {
        this.idLuz = idLuz;
    }

    public void encender() {
        this.encendida = true;
    }

    public void apagar() {
        this.encendida = false;
        this.nivelBrillo = 0;
    }

    public void ajustarBrillo(int nuevoNivel) {
        if (encendida == true) {
            if (nuevoNivel >= 0 && nuevoNivel <= 100) {
                this.nivelBrillo = nuevoNivel;
            }
        }
    }

    public String mostrarEstado() {
        return "Luz " + idLuz + " - " + (encendida ? "Encendida" : "Apagada") + " - Brillo: " + nivelBrillo + "%";
    }
}