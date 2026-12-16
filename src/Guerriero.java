public class Guerriero extends Personaggio{

    public int stamina;

    public Guerriero(String nome, int vita, int attacco, int difesa, int livello, int stamina){
        super(nome, vita, attacco, difesa, livello);
        this.stamina=stamina;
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
    public void setStamina(int stamina){
        this.stamina=stamina;
    }

    @Override
    public int attacca(){
        return super.attacco;
    }

    @Override
    public int difesa(){
        return super.difesa;
    }
}
