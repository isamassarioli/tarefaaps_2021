package ciu;

import cci.ControladorPrincipal;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.sql.Date;

public class JanCadTurma extends JFrame implements ActionListener {
    private JPanel panel;
    private JTextField field, field1, field2, field3, field4;
    private JButton button;
    private ControladorPrincipal controlador;

    public JanCadTurma(ControladorPrincipal c) {
        controlador = c;
        panel = new JPanel();
        field = new JTextField();
        field.setPreferredSize(new Dimension(150, 30));
        field.setText("Horário da turma (Escreva Matutino, Vespertino ou Noturno)");
        field.addMouseListener(new MouseListener() {
            @Override
            public void mouseClicked(MouseEvent e) {

            }

            @Override
            public void mousePressed(MouseEvent e) {
                field.setText("");
            }

            @Override
            public void mouseReleased(MouseEvent e) {

            }

            @Override
            public void mouseEntered(MouseEvent e) {

            }

            @Override
            public void mouseExited(MouseEvent e) {

            }
        });
        field2 = new JTextField();
        field2.setPreferredSize(new Dimension(150, 30));
        field2.setText("Data de Início");
        field2.addMouseListener(new MouseListener() {
            @Override
            public void mouseClicked(MouseEvent e) {

            }

            @Override
            public void mousePressed(MouseEvent e) {
                field2.setText("");
            }

            @Override
            public void mouseReleased(MouseEvent e) {

            }

            @Override
            public void mouseEntered(MouseEvent e) {

            }

            @Override
            public void mouseExited(MouseEvent e) {

            }
        });
        field1 = new JTextField();
        field1.setPreferredSize(new Dimension(150, 30));
        field1.setText("Data do fim");
        field1.addMouseListener(new MouseListener() {
            @Override
            public void mouseClicked(MouseEvent e) {

            }

            @Override
            public void mousePressed(MouseEvent e) {
                field1.setText("");
            }

            @Override
            public void mouseReleased(MouseEvent e) {

            }

            @Override
            public void mouseEntered(MouseEvent e) {

            }

            @Override
            public void mouseExited(MouseEvent e) {

            }
        });

        button = new JButton("Cadastrar Turma");
        button.addActionListener(this);

        panel.add(field);
        panel.add(field1);
        panel.add(field2);
        panel.add(button);


        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setContentPane(panel);
        this.setSize(500, 500);
        this.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == button) {
            controlador.cadastrarAluno(
                    this.field.getText(),
                    Date.valueOf(this.field1.getText()),
                    Long.parseLong(this.field2.getText()));
        }
    }
}
