package Main;

import Agente.Agente;

import javax.swing.JOptionPane;

public class MainAgente
{
    public static void main(String[] args) {
        Agente[] agentes = new Agente[5];
        int cont = 0;
        int opcion;

        do {
            opcion = Integer.parseInt(JOptionPane.showInputDialog(
                    "===AGENTE INTELIGENTE ===\n" +
                            "1. Agregar nuevo agente (ingreso uno por uno)\n" +
                            "2. Modificar energía de un agente (por índice)\n" +
                            "3. Modificar estado de un agente (por índice)\n" +
                            "4. Mostrar estado de un agente (por índice)\n" +
                            "5. Salir"
            ));

            switch (opcion) {
                case 1:
                    if (cont < agentes.length) {
                        String nombre = JOptionPane.showInputDialog("Nombre del agente:");
                        int energia = Integer.parseInt(JOptionPane.showInputDialog("Nivel energía (0-100):"));
                        String estado = JOptionPane.showInputDialog("Estado (activo/inactivo):");
                        agentes[cont] = new Agente(nombre, energia, estado);
                        cont++;
                        JOptionPane.showMessageDialog(null, "Agente agregado. Espacios restantes: " + (agentes.length - cont));
                    } else {
                        JOptionPane.showMessageDialog(null, "Arreglo lleno.");
                    }
                    break;
                case 2:
                    if (cont > 0) {
                        int idx = Integer.parseInt(JOptionPane.showInputDialog("Índice del agente (0-" + (cont - 1) + "):"));
                        if (idx >= 0 && idx < cont) {
                            int energia = Integer.parseInt(JOptionPane.showInputDialog("Nueva energía (0-100):"));
                            agentes[idx].setNivelEnergia(energia);
                            JOptionPane.showMessageDialog(null, "Energía actualizada.");
                        } else {
                            JOptionPane.showMessageDialog(null, "Índice inválido.");
                        }
                    } else {
                        JOptionPane.showMessageDialog(null, "No hay agentes registrados.");
                    }
                    break;
                case 3:
                    if (cont > 0) {
                        int idx = Integer.parseInt(JOptionPane.showInputDialog("Índice del agente (0-" + (cont - 1) + "):"));
                        if (idx >= 0 && idx < cont) {
                            String estado = JOptionPane.showInputDialog("Nuevo estado (activo/inactivo):");
                            agentes[idx].setEstado(estado);
                            JOptionPane.showMessageDialog(null, "Estado actualizado.");
                        } else {
                            JOptionPane.showMessageDialog(null, "Índice inválido.");
                        }
                    } else {
                        JOptionPane.showMessageDialog(null, "No hay agentes registrados.");
                    }
                    break;
                case 4:
                    if (cont > 0) {
                        int idx = Integer.parseInt(JOptionPane.showInputDialog("Índice del agente (0-" + (cont - 1) + "):"));
                        if (idx >= 0 && idx < cont) {
                            JOptionPane.showMessageDialog(null, agentes[idx].mostrarEstado());
                        } else {
                            JOptionPane.showMessageDialog(null, "Índice inválido.");
                        }
                    } else {
                        JOptionPane.showMessageDialog(null, "No hay agentes registrados.");
                    }
                    break;
            }
        } while (opcion != 5);
    }
}