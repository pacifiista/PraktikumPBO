/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.polinema.ui;

import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class InfoKamarKosExample extends JFrame {

    public InfoKamarKosExample() {
        setTitle("Info Kamar Kos - SITEMAN-KOS");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(2, 2, 6, 6));
        panel.setBorder(BorderFactory.createTitledBorder("Info Kamar Kos"));
        panel.add(new JLabel("No. Kamar:"));
        panel.add(new JTextField(10));
        panel.add(new JLabel("Tarif / Bulan:"));
        panel.add(new JTextField(10));

        add(panel);
        pack();
        setLocationRelativeTo(null);
    }

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new InfoKamarKosExample().setVisible(true));
    }
}
