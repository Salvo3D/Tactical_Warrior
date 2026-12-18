public abstract class Nemico extends Personaggio {
    public Nemico(String nome,int vita,int attacco,int difesa,int livello){
        super(nome,vita,attacco,difesa,livello);
    }

    public abstract String getNome();

    public abstract void statistiche();
}
