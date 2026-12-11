public class Guerriero extends Personaggio{

    public Guerriero(String nome, int vita, int attacco, int difesa, int livello){
        super(nome, vita, attacco, difesa, livello);
    }

    @Override
    public void setVita(int vita){
        super.vita=vita;
    }

    @Override
    public void setAttacco(int attacco){
        super.attacco=attacco;
    }

    @Override
    public void setDifesa(int difesa){
        super.difesa=difesa;
    }

    @Override
    public void setLivello(int livello){
        super.livello=livello;
    }
}
