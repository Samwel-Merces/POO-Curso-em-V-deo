public class ControleRemoto implements Controlador {
    private int volume;
    private boolean ligado;
    private boolean tocando;


    public ControleRemoto() {
        this.volume = 50;
        this.ligado = false;
        this.tocando = false;
    }


    public int getVolume() {
        return volume;
    }


    public void setVolume(int volume) {
        this.volume = volume;
    }


    public boolean getLigado() {
        return ligado;
    }


    public void setLigado(boolean ligado) {
        this.ligado = ligado;
    }


    public boolean getTocando() {
        return tocando;
    }


    public void setTocando(boolean tocando) {
        this.tocando = tocando;
    }

    //abstratos

    @Override
    public void abrirMenu() {
        System.out.println("Está Ligado? " + this.getLigado());
        System.out.println("Está Tocando? " + this.getTocando());
        System.out.print("Volume: " + this.getVolume());
        for(int i = 0; i<= this.getVolume(); i +=10){
            System.out.print("|");
        }

        
    }


    @Override
    public void desligar() {
        this.setLigado(false);
    }


    @Override
    public void desligarMudo() {
        
    }


    @Override
    public void fecharMenu() {
        System.out.println("Fechando Menu...");
        
    }


    @Override
    public void ligar() {
        this.setLigado(true);
        
    }


    @Override
    public void ligarMudo() {
        
    }


    @Override
    public void maisVolume() {
        if(this.ligado){
            setVolume(getVolume() + 5);
        }
        
    }


    @Override
    public void menosVolume() {
        if(this.ligado){
            this.setVolume(getVolume() -5);
        }
        
    }


    @Override
    public void pause() {
        
    }


    @Override
    public void play() {
        
    }

    //metodos abstratos


}







