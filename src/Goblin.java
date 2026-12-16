public class Goblin extends Nemico{
    public Goblin(String nome, int vita, int attacco, int difesa, int livello){
        super(nome, vita, attacco, difesa, livello);
    }

    @Override
    public void setVita(int vita) {
    }

    @Override
    public void setAttacco(int attacco) {
    }

    @Override
    public void setDifesa(int difesa) {
    }

    @Override
    public void setLivello(int livello) {
    }

    @Override
    public int attacca() {
        return 0;
    }

    @Override
    public int difesa() {
        return 0;
    }

    @Override
    public void statistiche(){
        System.out.println("GOBLIN\nVita: " + vita + "\nLivello: " + livello);
    }
}
