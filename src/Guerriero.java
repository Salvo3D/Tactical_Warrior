import java.util.Random;
public class Guerriero extends Personaggio{

    Random random = new Random();
    public int stamina;

    public Guerriero(String nome, int vita, int attacco, int difesa, int livello, int stamina){
        super(nome, vita, attacco, difesa, livello);
        this.stamina=stamina;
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

    public void ricaricaStamina(int stamina){
        this.stamina=stamina;
    }

    @Override
    public int attacca(){
        stamina--;
        return super.attacco;
    }

    @Override
    public int difendi(int danno){
        int difesaRandom=random.nextInt(10)+1;
        if(stamina>0 && difesaRandom>5){
            stamina--;
            return (danno-=difesa);
        }else{
            if(difesaRandom<=5){
                System.out.println("Difesa fallita");
            }else if(stamina==0){
                System.out.println("Stamina esaurita");
            }
            return danno;
        }
    }

    @Override
    public void isAttaccato(int danno){
        super.vita-=danno;
    }

    public void riposa(){
        stamina+=5;
        if(stamina>10){
            stamina=10;
        }
    }
}
