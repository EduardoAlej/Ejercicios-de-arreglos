package Main;

import SistemaSeguridad.SistemaSeguridad;

import javax.swing.JOptionPane;

public class MainSistemaSeguridad
{
    public static void main(String[] args) {
        SistemaSeguridad[] sistemas = new SistemaSeguridad[5];
        int cont = 0;
        int opcion;

        do {
            opcion = Integer.parseInt(JOptionPane.showInputDialog(
                    "=== EJERCICIO 1: SISTEMA DE SEGURIDAD ===\n" +
                            "1. Registrar sistema nuevo\n" +
                            "2. Registrar intento fallido (por índice)\n" +
                            "3. Reiniciar contador (por índice)\n" +
                            "4. Mostrar TODOS los sistemas (recorre arreglo completo con length)\n" +
                            "5. Salir"
            ));

            switch (opcion) {
                case 1:
                    if (cont < sistemas.length) {
                        String nombre = JOptionPane.showInputDialog("Nombre del sistema:");
                        sistemas[cont] = new SistemaSeguridad(nombre);
                        cont++;
                        JOptionPane.showMessageDialog(null, "Sistema agregado. Espacios restantes: " + (sistemas.length - cont));
                    } else {
                        JOptionPane.showMessageDialog(null, "Arreglo lleno.");
                    }
                    break;
                case 2:
                    if (cont > 0) {
                        int idx = Integer.parseInt(JOptionPane.showInputDialog("Índice del sistema (0-" + (cont - 1) + "):"));
                        if (idx >= 0 && idx < cont) {
                            sistemas[idx].registrarIntentoFallido();
                            JOptionPane.showMessageDialog(null, "Intento fallido registrado. Total: " + sistemas[idx].getIntentosFallidos());
                        } else {
                            JOptionPane.showMessageDialog(null, "Índice inválido.");
                        }
                    } else {
                        JOptionPane.showMessageDialog(null, "No hay sistemas registrados.");
                    }
                    break;
                case 3:
                    if (cont > 0) {
                        int idx = Integer.parseInt(JOptionPane.showInputDialog("Índice del sistema (0-" + (cont - 1) + "):"));
                        if (idx >= 0 && idx < cont) {
                            sistemas[idx].reiniciarContador();
                            JOptionPane.showMessageDialog(null, "Contador reiniciado.");
                        } else {
                            JOptionPane.showMessageDialog(null, "Índice inválido.");
                        }
                    } else {
                        JOptionPane.showMessageDialog(null, "No hay sistemas registrados.");
                    }
                    break;
                case 4:
                    String mensaje = "\n=== LISTA COMPLETA DE SISTEMAS (usando length) ===\n";
                    for (int i = 0; i < sistemas.length; i++) {
                        if (sistemas[i] != null) {
                            mensaje += "[" + i + "] " + sistemas[i].getNombreSistema() +
                                    " - Intentos: " + sistemas[i].getIntentosFallidos() +
                                    " - " + sistemas[i].mostrarEstado() + "\n";
                        } else {
                            mensaje += "[" + i + "] Vacío\n";
                        }
                    }
                    JOptionPane.showMessageDialog(null, mensaje);
                    break;
            }
        } while (opcion != 5);
    }
}