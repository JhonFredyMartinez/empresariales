/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.empresariales;

import javax.swing.JOptionPane;

public class Empresariales {

    public static void main(String[] args) {
        // Objeto ArbolNavidad
        ArbolNavidad arbol = new ArbolNavidad("Verde", 150, 20, "Estrella dorada", true);

        // Objeto Nino
        Nino nino = new Nino("Carlos", 10, 1.35, "Alero", 0);

        // Objeto Banco
        Banco banco = new Banco("Banco Nacional", "Bogotá", 5000000.0, 300, true);

        String mensaje = "Color del árbol: " + arbol.getColor() + "\n"
                       + "Nombre del niño: " + nino.getNombre() + "\n"
                       + "Nombre del banco: " + banco.getNombre();

        JOptionPane.showMessageDialog(null, mensaje, "Información de objetos", JOptionPane.INFORMATION_MESSAGE);
    }
}
