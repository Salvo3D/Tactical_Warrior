public class Arciere extends Personaggio{

    public int frecce;

    public Arciere(String nome,int vita,int attacco,int difesa,int livello,int frecce){
        super(nome,vita,attacco,difesa,livello);
        this.frecce=frecce;
    }

    @Override
    public void setVita(int vita){
        super.vita+=vita;
    }

    @Override
    public int getVita(){
        return super.vita;
    }

/*    @Override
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
 */

    @Override
    public int attacca(){
        if(frecce>0) {
            return super.attacco;
        }else{
            System.out.println("Frecce esaurite");
            return 0;
        }
    }

    @Override
    public int difendi(int danno){
        return (danno-=difesa);
    }

    @Override
    public void isAttaccato(int danno){
        super.vita-=danno;
    }

    public void ricaricaFrecce() {
        this.frecce+=5;
        if(frecce>10){
            frecce=10;
        }
    }
}
