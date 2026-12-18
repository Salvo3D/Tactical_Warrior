public abstract class Personaggio {

    public String nome;
    public int vita;
    public int attacco;
    public int difesa;
    public int livello;

    public Personaggio(String nome, int vita, int attacco, int difesa, int livello){
        this.nome=nome;
        this.vita=vita;
        this.attacco=attacco;
        this.difesa=difesa;
        this.livello=livello;
    }

    public String toString(){
        return ("Nome: " + nome + "\nVita: " + vita + "\nAttacco: " + attacco + "\nDifesa: " + difesa + "\nLivello: " + livello);
    }

    public abstract void setVita(int vita);
    public abstract int getVita();

    //public abstract void setAttacco(int attacco);
    //public abstract void setDifesa(int difesa);
    //public abstract void setLivello(int livello);

    public abstract int attacca();
    public abstract int difesa();

    public abstract void isAttaccato(int danno);
}