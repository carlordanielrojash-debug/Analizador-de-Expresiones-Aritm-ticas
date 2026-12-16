/*
 * Instituto Tecnologico Superior de Tacambaro
 * Ingenieria en sistemas computacionales
 * Lenguajes y Autómatas II, 7 semestre
 * Profesor: Oscar Alvarez Arriaga
 * Alumno: Carlos Daniel Rojas Hernandez
 * No Control: 23940012
 * Descripción: Menu/Programa para realizar las tareas de poner parentesis a una expresion aritmetica, arbol binario, recorridos (PreOrden, InOrden y PostOrden) y cuadruplo
 */
package Practica;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

public class Menu extends JFrame {

    public Menu() {
        Metodos metodos = new Metodos();

        setTitle("Arbol de Expresion y Cuadruplo");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridBagLayout());
        setSize(560, 640);

        GridBagConstraints bag = new GridBagConstraints();
        bag.insets = new Insets(5, 6, 5, 6);
        bag.fill = GridBagConstraints.HORIZONTAL;

        // Seccion de expresion aritmetica
        bag.gridx = 0;
        bag.gridy = 0;
        bag.weightx = 0.0;
        add(new JLabel("Expresión"), bag);

        JTextField expre = new JTextField(20);
        bag.gridx = 1;
        bag.weightx = 1.0;
        add(expre, bag);

        JButton generar = new JButton("Generar");
        bag.gridx = 2;
        bag.weightx = 0.0;
        add(generar, bag);

        // Con parentesis
        bag.gridx = 0;
        bag.gridy = 1;
        bag.gridwidth = 1;
        bag.weightx = 0.0;
        add(new JLabel("Con parentesis"), bag);

        JTextField paren = new JTextField(20);
        bag.gridx = 1;
        bag.gridy = 1;
        bag.gridwidth = 2;
        bag.weightx = 1.0;
        add(paren, bag);

        // Seccion de recorridos
        bag.gridx = 0;
        bag.gridy = 2;
        bag.gridwidth = 3;
        add(new JLabel("Recorridos"), bag);

        bag.gridwidth = 1;
        bag.weightx = 0.0;

        bag.gridx = 0;
        bag.gridy = 3;
        add(new JLabel("  PreOrden"), bag);

        bag.gridx = 0;
        bag.gridy = 4;
        add(new JLabel("  InOrden"), bag);

        bag.gridx = 0;
        bag.gridy = 5;
        add(new JLabel("  PostOrden"), bag);

        bag.gridx = 1;
        bag.gridwidth = 2;
        bag.weightx = 1.0;

        JTextField pre = new JTextField(20);
        bag.gridy = 3;
        add(pre, bag);

        JTextField in = new JTextField(20);
        bag.gridy = 4;
        add(in, bag);

        JTextField pos = new JTextField(20);
        bag.gridy = 5;
        add(pos, bag);

        // Seccion de cuadruplos
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("N.");
        model.addColumn("Op");
        model.addColumn("Arg1");
        model.addColumn("Arg2");
        model.addColumn("Resultado");

        JTable tabla = new JTable(model);
        JScrollPane scroll = new JScrollPane(tabla);

        bag.gridx = 0;
        bag.gridy = 6;
        bag.gridwidth = 3;
        bag.weightx = 1.0;
        bag.weighty = 1.0;
        bag.fill = GridBagConstraints.BOTH;
        add(scroll, bag);

        // Boton guardar archivo
        JButton guardar = new JButton("Guardar TXT");
        bag.gridx = 0;
        bag.gridy = 7;
        bag.gridwidth = 3;
        bag.weightx = 0.0;
        bag.weighty = 0.0;
        bag.fill = GridBagConstraints.HORIZONTAL;
        add(guardar, bag);

        // Evento del boton Generar
        generar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String entrada = expre.getText().trim();
                if (entrada.isEmpty()) {
                    JOptionPane.showMessageDialog(Menu.this, "Ingresa una expresión aritmética.");
                    return;
                }

                try {
                    String parentizada = metodos.paretesis(entrada);
                    paren.setText(parentizada);

                    String[] recorridas = metodos.arbol(parentizada);
                    pre.setText(recorridas[0]);
                    in.setText(recorridas[1]);
                    pos.setText(recorridas[2]);

                    metodos.cuadruplos(model, recorridas[0]);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(
                            Menu.this,
                            "Error al procesar la expresión: " + ex.getMessage(),
                            "Error",
                            JOptionPane.ERROR_MESSAGE
                    );
                }
            }
        });

        // Evento del boton Guardar TXT
        guardar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (model.getRowCount() == 0) {
                    JOptionPane.showMessageDialog(Menu.this, "Primero genera los cuádruplos antes de guardar.");
                    return;
                }
                String contenido = "Expresión: " + expre.getText().trim()
                        + "\nCon paréntesis: " + paren.getText()
                        + "\nPreOrden: " + pre.getText()
                        + "\nInOrden: " + in.getText()
                        + "\nPostOrden: " + pos.getText()
                        + "\n\nCuádruplos:\n" + metodos.registro(model);
                metodos.CrearArchivo(contenido);
            }
        });

        setLocationRelativeTo(null);
        setVisible(true);
    }

    public static void main(String[] args) {
        new Menu();
    }
}