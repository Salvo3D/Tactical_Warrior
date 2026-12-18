public abstract class Personaggio implements Azioni{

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
        return ("Nome: " + nome + " | Vita: " + vita + " | Attacco: " + attacco + " | Difesa: " + difesa + " | Livello: " + livello);
    }

    public abstract void setVita(int vita);
    public abstract int getVita();

    @Override
    public abstract int attacca();
    @Override
    public abstract int difendi(int danno);

    public abstract void isAttaccato(int danno);
}