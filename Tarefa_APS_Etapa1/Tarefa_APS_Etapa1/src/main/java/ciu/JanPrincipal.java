package ciu;

import cci.ControladorPrincipal;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;

public class JanPrincipal extends JFrame implements ActionListener {

    private ControladorPrincipal controlador;
    private JButton botao1;
    private JPanel panel;

    public JanPrincipal(ControladorPrincipal c) {

        super("Cadastro de Curso");

        controlador = c;
        panel = new JPanel();
        panel.setBackground(Color.red);

        this.setContentPane(panel);
        this.setSize(500, 500);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setVisible(true);

        botao1 = new JButton("Cadastrar Curso");
        botao1.setVisible(true);
        botao1.setBackground(Color.white);
        botao1.setEnabled(true);
        botao1.setMnemonic(KeyEvent.VK_B);
        botao1.setText("CADASTRAR CURSO");
        botao1.setForeground(Color.black);
        botao1.setToolTipText("Clique aqui para cadastrar um curso");
        botao1.setHorizontalTextPosition(AbstractButton.RIGHT);
        botao1.addActionListener(this);
        botao1.setFont(new Font("Script", Font.ITALIC, 20));

        panel.add(botao1);
        this.setSize(600, 200);
        this.setLocation(50, 50);
        this.setTitle("CADASTRO DE CURSO");
    }

    public static void main (String[] args){


    }
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == botao1) {
            controlador.exibirJanCadCurso();

        }
    }
}