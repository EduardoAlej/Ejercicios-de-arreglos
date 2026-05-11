package Main;

import LuzInteligente.LuzInteligente;

import javax.swing.JOptionPane;

public class MainLuzInteligente
{
    public static void main(String[] args) {
        LuzInteligente[] luces = new LuzInteligente[5];
        int cont = 0;
        int opcion;

        do {
            opcion = Integer.parseInt(JOptionPane.showInputDialog(
                    "LUZ INTELIGENTE \n" +
                            "1. Agregar nueva luz (ingreso uno por uno)\n" +
                            "2. Encender luz (por índice)\n" +
                            "3. Apagar luz (por índice)\n" +
                            "4. Ajustar brillo (por índice)\n" +
                            "5. Mostrar estado de una luz (por índice)\n" +
                            "6. Salir"
            ));

            switch (opcion) {
                case 1:
                    if (cont < luces.length) {
                        String id = JOptionPane.showInputDialog("ID de la luz:");
                        luces[cont] = new LuzInteligente(id);
                        cont++;
                        JOptionPane.showMessageDialog(null, "Luz agregada. Espacios restantes: " + (luces.length - cont));
                    } else {
                        JOptionPane.showMessageDialog(null, "Arreglo lleno.");
                    }
                    break;
                case 2:
                    if (cont > 0) {
                        int idx = Integer.parseInt(JOptionPane.showInputDialog("Índice de la luz (0-" + (cont - 1) + "):"));
                        if (idx >= 0 && idx < cont) {
                            luces[idx].encender();
                            JOptionPane.showMessageDialog(null, "Luz encendida.");
                        } else {
                            JOptionPane.showMessageDialog(null, "Índice inválido.");
                        }
                    } else {
                        JOptionPane.showMessageDialog(null, "No hay luces registradas.");
                    }
                    break;
                case 3:
                    if (cont > 0) {
                        int idx = Integer.parseInt(JOptionPane.showInputDialog("Índice de la luz (0-" + (cont - 1) + "):"));
                        if (idx >= 0 && idx < cont) {
                            luces[idx].apagar();
                            JOptionPane.showMessageDialog(null, "Luz apagada.");
                        } else {
                            JOptionPane.showMessageDialog(null, "Índice inválido.");
                        }
                    } else {
                        JOptionPane.showMessageDialog(null, "No hay luces registradas.");
                    }
                    break;
                case 4:
                    if (cont > 0) {
                        int idx = Integer.parseInt(JOptionPane.showInputDialog("Índice de la luz (0-" + (cont - 1) + "):"));
                        if (idx >= 0 && idx < cont) {
                            int brillo = Integer.parseInt(JOptionPane.showInputDialog("Nuevo brillo (0-100):"));
                            luces[idx].ajustarBrillo(brillo);
                            JOptionPane.showMessageDialog(null, "Brillo ajustado a " + luces[idx].getNivelBrillo() + "%");
                        } else {
                            JOptionPane.showMessageDialog(null, "Índice inválido.");
                        }
                    } else {
                        JOptionPane.showMessageDialog(null, "No hay luces registradas.");
                    }
                    break;
                case 5:
                    if (cont > 0) {
                        int idx = Integer.parseInt(JOptionPane.showInputDialog("Índice de la luz (0-" + (cont - 1) + "):"));
                        if (idx >= 0 && idx < cont) {
                            JOptionPane.showMessageDialog(null, luces[idx].mostrarEstado());
                        } else {
                            JOptionPane.showMessageDialog(null, "Índice inválido.");
                        }
                    } else {
                        JOptionPane.showMessageDialog(null, "No hay luces registradas.");
                    }
                    break;
            }
        } while (opcion != 6);
    }
}