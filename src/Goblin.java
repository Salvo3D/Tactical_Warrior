public class Goblin extends Nemico{
    public Goblin(String nome, int vita, int attacco, int difesa, int livello){
        super(nome, vita, attacco, difesa, livello);
    }

    @Override
    public void setVita(int vita) {
        super.vita+=vita;
    }

    @Override
    public int getVita(){
        return super.vita;
    }

/*
    @Override
    public void setAttacco(int attacco) {
        super.attacco=attacco;
    }

    @Override
    public void setDifesa(int difesa) {
        super.difesa=difesa;
    }

    @Override
    public void setLivello(int livello) {
        super.livello=livello;
    }
 */

    @Override
    public int attacca() {
        return attacco;
    }

    @Override
    public int difendi(int danno) {
        return (danno-=difesa);
    }

    @Override
    public void isAttaccato(int danno){
        super.vita-=danno;
    }

    @Override
    public void statistiche(){
        System.out.println("GOBLIN\nVita: " + vita + "\nLivello: " + livello);
    }
}
