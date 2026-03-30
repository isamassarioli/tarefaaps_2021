package cci;

import cgt.AplGerenciarCurso;
import ciu.JanCadCurso;
import ciu.JanPrincipal;
import javax.swing.*;


public class ControladorPrincipal {
    /**
     * @param args the command line arguments
     */
    private static JanPrincipal janPrincipal;
    private static JanCadCurso janCadCurso;
    private static AplGerenciarCurso aplGerenciarCurso;
    private static final ControladorPrincipal controlador = new ControladorPrincipal();


    public static void main(String[] args) {
        // TODO code application logic here
        exibirJanPrincipal();
    }


    public static void exibirJanPrincipal() {
        if (janPrincipal == null)
            janPrincipal = new JanPrincipal(controlador);
        janPrincipal.setVisible(true);

    }

    public static void exibirJanCadCurso() {
        if (janCadCurso == null)
            janCadCurso = new JanCadCurso(controlador);
        janPrincipal.setVisible(false);
        janCadCurso.setVisible(true);

    }

    public void cadastrarCurso(String nome, int cargaHoraria) {
        if (aplGerenciarCurso == null)
            aplGerenciarCurso = new AplGerenciarCurso();
        int r = aplGerenciarCurso.criarCurso(nome, cargaHoraria);
        if (r == 0) {
            JOptionPane.showMessageDialog(null, "Curso criado com sucesso", "Sucesso!", JOptionPane.INFORMATION_MESSAGE);
            janCadCurso.setVisible(false);
            janPrincipal.setVisible(true);
        } else {
            JOptionPane.showMessageDialog(null, "O nome do curso deve ter ao menos 4 caracteres", "Erro!", JOptionPane.ERROR_MESSAGE);
        }
    }

}


