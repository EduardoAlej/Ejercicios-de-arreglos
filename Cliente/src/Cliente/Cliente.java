package Cliente;

public class Cliente
{
    private String nombre;
    private String tipoCliente;
    private double totalCompra;

    public Cliente(String nombre, String tipoCliente, double totalCompra) {
        this.nombre = nombre;
        setTipoCliente(tipoCliente);
        setTotalCompra(totalCompra);
    }

    public String getNombre() {
        return nombre;
    }

    public String getTipoCliente() {
        return tipoCliente;
    }

    public double getTotalCompra() {
        return totalCompra;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setTipoCliente(String tipoCliente) {
        if (tipoCliente.equals("premium") || tipoCliente.equals("estandar")) {
            this.tipoCliente = tipoCliente;
        } else {
            this.tipoCliente = "estandar";
        }
    }

    public void setTotalCompra(double totalCompra) {
        if (totalCompra >= 0) {
            this.totalCompra = totalCompra;
        } else {
            this.totalCompra = 0;
        }
    }

    public double calcularDescuento() {
        if (tipoCliente.equals("premium")) {
            return totalCompra * 0.80;
        } else {
            return totalCompra * 0.90;
        }
    }

    public String mostrarResumen() {
        double montoFinal = calcularDescuento();
        return "Cliente: " + nombre + " - Tipo: " + tipoCliente + "\n" +
                "Total compra: $" + totalCompra + " - Monto con descuento: $" + montoFinal;
    }
}