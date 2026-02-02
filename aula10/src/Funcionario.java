public class Funcionario {
    private String setor;
    private boolean Trabalhando;



    public void mudarTrabalho(){
        this.Trabalhando = ! this.Trabalhando;
    }



    public String getSetor() {
        return setor;
    }
    public void setSetor(String setor) {
        this.setor = setor;
    }
    public boolean getTrabalhando() {
        return Trabalhando;
    }
    public void setTrabalhando(boolean trabalhando) {
        Trabalhando = trabalhando;
    }
    




    
}
