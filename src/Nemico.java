public abstract class Nemico extends Personaggio {
    public Nemico(String nome,int vita,int attacco,int difesa,int livello){
        super(nome,vita,attacco,difesa,livello);
    }

    public abstract void statistiche();
}
