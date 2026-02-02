public class Livro implements Publlicacao {


    private String titulo;
    private String autor;
    private int totPaginas;
    private int pagAtual;
    private boolean aberto;
    private Pessoa leito;

    public Livro(String autor, Pessoa leito, String titulo, int totPaginas) {
        this.autor = autor;
        this.leito = leito;
        this.titulo = titulo;
        this.totPaginas = totPaginas;
        this.aberto = false;
        this.pagAtual = 0;
    }


@Override
    public String toString() {
        return "Livro [titulo=" + titulo + ", autor=" + autor + ", totPaginas=" + totPaginas + ", pagAtual=" + pagAtual
                + ", aberto=" + aberto + ", leito=" + leito + "]";
    }



public String getTitulo() {
    return titulo;
}



public void setTitulo(String titulo) {
    this.titulo = titulo;
}



public String getAutor() {
    return autor;
}



public void setAutor(String autor) {
    this.autor = autor;
}


public int getTotPaginas() {
    return totPaginas;
}


public void setTotPaginas(int totPaginas) {
    this.totPaginas = totPaginas;
}


public int getPagAtual() {
    return pagAtual;
}


public void setPagAtual(int pagAtual) {
    this.pagAtual = pagAtual;
}


public boolean getAberto() {
    return aberto;
}



public void setAberto(boolean aberto) {
    this.aberto = aberto;
}



public Pessoa getLeito() {
    return leito;
}


public void setLeito(Pessoa leito) {
    this.leito = leito;
}


@Override
public void abrir() {
    this.aberto = true;

}


@Override
public void avancarPag() {
    this.pagAtual ++;
       
}


@Override
public void fechar() {
    this.aberto = false;
    
}


@Override
public void folhear(int p) {
    this.setPagAtual(p);

   
    
}


@Override
public void voltarPag() {
    this.pagAtual --;
   
}



}
