public class aluno extends Pessoa {
    private int matricula;
    private String curso;





public aluno(int matricula, String curso) {
        this.matricula = matricula;
        this.curso = curso;
    }


public void cancelMatri(){
    
}

public int getMatricula() {
        return matricula;
    }



    public void setMatricula(int matricula) {
        this.matricula = matricula;
    }



    public String getCurso() {
        return curso;
    }



    public void setCurso(String curso) {
        this.curso = curso;
    }





}
