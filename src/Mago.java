public class Mago extends Personaggio{

    public int mana;

    public Mago(String nome,int vita,int attacco,int difesa,int livello,int mana){
        super(nome,vita,attacco,difesa,livello);
        this.mana=mana;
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

    @Override
    public int attacca(){
        return super.attacco;
    }

    @Override
    public int difesa(){
        return super.difesa;
    }

    public void setMana(int mana) {
        this.mana = mana;
    }
}
