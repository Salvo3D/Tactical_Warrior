import java.util.Random;

public class Mago extends Personaggio{

    Random random = new Random();
    public int mana;

    public Mago(String nome,int vita,int attacco,int difesa,int livello,int mana){
        super(nome,vita,attacco,difesa,livello);
        this.mana=mana;
    }

    @Override
    public void setVita(int vita){
        super.vita+=vita;
    }

    @Override
    public int getVita(){
        return super.vita;
    }

/*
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
*/

    @Override
    public int attacca(){
        mana--;
        return super.attacco;
    }

    @Override
    public int difendi(int danno){
        int difesaRandom=random.nextInt(10)+1;
        if(mana>0 && difesaRandom>8){
            mana++;
            return (danno-=difesa);
        }else{
            System.out.println("Mana insufficiente");
            return danno;
        }
    }

    @Override
    public void isAttaccato(int danno){
        super.vita-=danno;
    }

    public void ricaricaMana() {
        this.mana+=5;
        if(mana>10){
            mana=10;
        }
    }
}
