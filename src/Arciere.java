public class Arciere extends Personaggio{
    public int frecce;
    public Arciere(String nome,int vita,int attacco,int difesa,int livello,int frecce){
        super(nome,vita,attacco,difesa,livello);
        this.frecce=frecce;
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

    public void setFrecce(int frecce) {
        this.frecce = frecce;
    }
}
