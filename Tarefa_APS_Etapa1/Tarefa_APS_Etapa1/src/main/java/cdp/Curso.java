package cdp;

public class Curso {
    private String nome;
    private int cargaHoraria;

    public Curso(String nome, int cargaHoraria) {
        this.nome = nome;
        this.cargaHoraria = cargaHoraria;
    }

    @Override
    public String toString(){
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setCarga(int cargaHoraria) {
        this.cargaHoraria = cargaHoraria;
    }
}

