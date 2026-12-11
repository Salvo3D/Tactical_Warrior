public abstract class Personaggio {

    public String nome;
    public int vita;
    public int attacco;
    public int difesa;
    public int livello;

    public Personaggio(){}

    public void attacca(){}

    public void difesa(){}

    public void SetLivello(){}

    public String toString(){
        return ("Nome: " + nome + "\nVita: " + vita + "\nAttacco: " + attacco + "\nDifesa: " + difesa + "\nLivello: " + livello);
    }
}
