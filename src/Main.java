public class Main{
    public static void main(String[] args) {

        Guerriero guerriero = new Guerriero("guerriero",100,25,20,1,5);

        Mago mago = new Mago("mago",100,35,10,1,5);

        Arciere arciere = new Arciere("arciere",100,40,5,1,10);

        Goblin goblin1 = new Goblin("goblin delle ande",80,20,5,1);

        Goblin goblin2 = new Goblin("goblin delle caverne",60,30,20,3);

        Orco orco = new Orco("orco",150,35,25,1);

        //ciclo che fa funzionare il gioco (tutti morti)
        while(((guerriero.getVita()>0) && (mago.getVita()>0) && (arciere.getVita()>0)) || ((goblin1.getVita()>0) && (goblin2.getVita()>0) && (orco.getVita()>0))){



            if((guerriero.getVita()==0) && (mago.getVita()==0) && (arciere.getVita()==0)){
                System.out.println("Hai perso");
                break;
            }
            if((goblin1.getVita()==0) && (goblin2.getVita()==0) && (orco.getVita()==0)){
                System.out.println("Hai vinto");
                break;
            }
        }

    }
}
//orco attacca mago --> int danno = orco.attacca();
//mago difende --> mago.isAttaccato(mago.difesa(danno));
//mago NO dif --> mago.isAttaccato(danno);