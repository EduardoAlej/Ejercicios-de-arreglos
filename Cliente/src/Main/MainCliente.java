package Main;

import Cliente.Cliente;

import javax.swing.JOptionPane;

public class MainCliente
{
    public static void main(String[] args) {
        Cliente[] clientes = new Cliente[5];
        int cont = 0;
        int opcion;

        do {
            opcion = Integer.parseInt(JOptionPane.showInputDialog(
                    "=== CLIENTE CON DESCUENTO ===\n" +
                            "1. Agregar nuevo cliente (ingreso uno por uno)\n" +
                            "2. Modificar tipo de cliente (por índice)\n" +
                            "3. Modificar total compra (por índice)\n" +
                            "4. Mostrar resumen con descuento (por índice)\n" +
                            "5. Salir"
            ));

            switch (opcion) {
                case 1:
                    if (cont < clientes.length) {
                        String nombre = JOptionPane.showInputDialog("Nombre del cliente:");
                        String tipo = JOptionPane.showInputDialog("Tipo (premium/estandar):");
                        double total = Double.parseDouble(JOptionPane.showInputDialog("Total compra:"));
                        clientes[cont] = new Cliente(nombre, tipo, total);
                        cont++;
                        JOptionPane.showMessageDialog(null, "Cliente agregado. Espacios restantes: " + (clientes.length - cont));
                    } else {
                        JOptionPane.showMessageDialog(null, "Arreglo lleno.");
                    }
                    break;
                case 2:
                    if (cont > 0) {
                        int idx = Integer.parseInt(JOptionPane.showInputDialog("Índice del cliente (0-" + (cont - 1) + "):"));
                        if (idx >= 0 && idx < cont) {
                            String tipo = JOptionPane.showInputDialog("Nuevo tipo (premium/estandar):");
                            clientes[idx].setTipoCliente(tipo);
                            JOptionPane.showMessageDialog(null, "Tipo actualizado.");
                        } else {
                            JOptionPane.showMessageDialog(null, "Índice inválido.");
                        }
                    } else {
                        JOptionPane.showMessageDialog(null, "No hay clientes registrados.");
                    }
                    break;
                case 3:
                    if (cont > 0) {
                        int idx = Integer.parseInt(JOptionPane.showInputDialog("Índice del cliente (0-" + (cont - 1) + "):"));
                        if (idx >= 0 && idx < cont) {
                            double total = Double.parseDouble(JOptionPane.showInputDialog("Nuevo total compra:"));
                            clientes[idx].setTotalCompra(total);
                            JOptionPane.showMessageDialog(null, "Total actualizado.");
                        } else {
                            JOptionPane.showMessageDialog(null, "Índice inválido.");
                        }
                    } else {
                        JOptionPane.showMessageDialog(null, "No hay clientes registrados.");
                    }
                    break;
                case 4:
                    if (cont > 0) {
                        int idx = Integer.parseInt(JOptionPane.showInputDialog("Índice del cliente (0-" + (cont - 1) + "):"));
                        if (idx >= 0 && idx < cont) {
                            JOptionPane.showMessageDialog(null, clientes[idx].mostrarResumen());
                        } else {
                            JOptionPane.showMessageDialog(null, "Índice inválido.");
                        }
                    } else {
                        JOptionPane.showMessageDialog(null, "No hay clientes registrados.");
                    }
                    break;
            }
        } while (opcion != 5);
    }
}