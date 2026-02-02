public class Visualizacao {
    private gafanhoto espectador;
    private Video filme;

    public Visualizacao(gafanhoto espectador, Video filme) {
        this.espectador = espectador;
        this.filme = filme;
        this.espectador.setTotAssistido(this.espectador.getTotAssistido() + 1);
        this.filme.setViews(this.filme.getViews() + 1);
    }

    public void avaliar(){
        this.filme.setAvaliacao(5);
    }

    public void avaliar(int nota){
        this.filme.setAvaliacao(nota);
    }

    public void avaliar(float porcentagem){
        int ava = 0;
        if(porcentagem <=30){
            ava = 3;
        }else if (porcentagem <=70){
            ava = 6;
        }else if(porcentagem <=80){
            ava = 8;
        }else{
            ava = 10;
        }
        this.filme.setAvaliacao(ava);
    }


    public gafanhoto getEspectador() {
        return espectador;
    }
    public void setEspectador(gafanhoto espectador) {
        this.espectador = espectador;
    }
    public Video getFilme() {
        return filme;
    }
    public void setFilme(Video filme) {
        this.filme = filme;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Visualizacao{");
        sb.append("espectador=").append(espectador);
        sb.append(", filme=").append(filme);
        sb.append('}');
        return sb.toString();
    }






    
}
