public class Professor extends Pessoa {
    private String especialidade;
    private float salario;




    
    public Professor(String especialidade, float salario) {
        this.especialidade = especialidade;
        this.salario = salario;
    }


    public String getEspecialidade() {
        return especialidade;
    }
    public void setEspecialidade(String especialidade) {
        this.especialidade = especialidade;
    }
    public float getSalario() {
        return salario;
    }
    public void setSalario(float salario) {
        this.salario = salario;
    }

public void receberAument(float aumento){
    if(aumento >0){
        this.salario += aumento;
    }

}




    
    
}
