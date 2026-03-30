package cgt;

import cdp.Curso;
import java.util.ArrayList;

public class AplGerenciarCurso {
    private final ArrayList<Curso> lstCursos = new ArrayList();

    public int criarCurso(String nome, int cargaHoraria){
        if (nome.length()>3){
            Curso novo = new Curso(nome, cargaHoraria);
            lstCursos.add(novo);
            return 0;
        }
        else
            return 1;
    }

    public int criarCurso(String nome) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }
}
