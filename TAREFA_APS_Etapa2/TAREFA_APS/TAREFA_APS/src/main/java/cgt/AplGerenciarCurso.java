package cgt;

import java.util.ArrayList;
import java.util.Date;

import cdp.Curso;
import cdp.Turma;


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

    private final ArrayList<Turma> lstTurmas = new ArrayList();

    public int criarTurma(String horario, int limiteAlunos, boolean fechada, Date dataInicio, Date dataFim){
        if (horario.length()>3){
            Turma novaTurma = new Turma(horario, limiteAlunos, fechada, dataInicio, dataFim);
            lstTurmas.add(novaTurma);
            return 0;
        }
        else
            return 1;
    }

}
