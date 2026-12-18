import java.util.Scanner;
import java.util.Random;
public class Main{
    public static void main (String[] args) {

        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        Guerriero guerriero = new Guerriero("Alfonso",100,25,20,1,5);
        Mago mago = new Mago("Mulino",100,35,10,1,5);
        Arciere arciere = new Arciere("Sniper",100,40,5,1,10);

        Goblin goblin1 = new Goblin("Goblin delle Ande",80,20,5,1);
        Goblin goblin2 = new Goblin("Goblin delle Caverne",60,30,20,3);
        Orco orco = new Orco("Orcu",150,35,25,1);

        System.out.println("TACTICAL WARRIOR");
        System.out.println();
        System.out.println("I tuoi eroi:");
        System.out.println("Guerriero: \n" + guerriero);
        System.out.println("\nArciere: \n" + arciere);
        System.out.println("\nMago: \n" + mago);
        System.out.println();
        System.out.println("I nemici:");
        System.out.println("Goblin: \n" + goblin1);
        System.out.println("\nGoblin: \n" + goblin2);
        System.out.println("\nOrco: \n" + orco);
        System.out.println();

        int personaggio;
        int mossa;
        int nemico;
        int danno;
        int difesa;

        boolean run = true;
        //ciclo che fa funzionare il gioco (tutti morti)
        while(run){

            boolean turno = true;
            if(turno){
                System.out.print("Scegli il personaggio: 1=Guerriero 2=Mago 3=Arciere --> ");
                personaggio = sc.nextInt();
                switch(personaggio){
                    case 1://guerriero
                        System.out.print("scegli la mossa: 1=Attacca 2=Riposa --> ");
                        mossa = sc.nextInt();
                        switch(mossa){
                            case 1:
                                System.out.print("Scegli chi attaccare: 1=goblin1 2=goblin2 3=orco -->");
                                nemico = sc.nextInt();
                                switch(nemico){
                                    case 1: goblin1.isAttaccato(guerriero.attacca());System.out.println("Hai attacato " + goblin1.getNome());break;
                                    case 2: goblin2.isAttaccato(guerriero.attacca());System.out.println("Hai attacato " + goblin2.getNome());break;
                                    case 3: orco.isAttaccato(guerriero.attacca());System.out.println("Hai attacato " + orco.getNome());break;
                                    default: System.out.println("Nemico non trovato, attacco vuoto");
                                }
                                break;
                            case 2: guerriero.riposa();break;
                            default: System.out.println("Mossa non valida");
                        }
                        break;
                    case 2://mago
                        System.out.print("scegli la mossa: 1=Attacca 2=Ricarica la Mana --> ");
                        mossa = sc.nextInt();
                        switch(mossa){
                            case 1:
                                System.out.print("Scegli chi attaccare: 1=goblin1 2=goblin2 3=orco -->");
                                nemico = sc.nextInt();
                                switch(nemico){
                                    case 1: goblin1.isAttaccato(mago.attacca());System.out.println("Hai attacato " + goblin1.getNome());break;
                                    case 2: goblin2.isAttaccato(mago.attacca());System.out.println("Hai attacato " + goblin2.getNome());break;
                                    case 3: orco.isAttaccato(mago.attacca());System.out.println("Hai attacato " + orco.getNome());break;
                                }
                                break;
                            case 2: mago.ricaricaMana();break;
                        }
                        break;
                    case 3://arciere
                        System.out.print("scegli la mossa: 1=Attacca 2=Ricarica le Frecce --> ");
                        mossa = sc.nextInt();
                        switch(mossa){
                            case 1:
                                System.out.print("Scegli chi attaccare: 1=goblin1 2=goblin2 3=orco --> ");
                                nemico = sc.nextInt();
                                switch(nemico){
                                    case 1: goblin1.isAttaccato(arciere.attacca());System.out.println("Hai attacato " + goblin1.getNome());break;
                                    case 2: goblin2.isAttaccato(arciere.attacca());System.out.println("Hai attacato " + goblin2.getNome());break;
                                    case 3: orco.isAttaccato(arciere.attacca());System.out.println("Hai attacato " + orco.getNome());break;
                                }
                                break;
                            case 2: arciere.ricaricaFrecce();break;
                        }
                        break;
                    default: System.out.print("Personaggio non trovato, salti il turno");
                }
                turno=false;
            }else{
                personaggio=rand.nextInt(3)+1;
                switch(personaggio){
                    case 1://goblin1
                        mossa=rand.nextInt(2)+1;
                        switch(mossa){
                            case 1:
                                danno=goblin1.attacca();
                                nemico=rand.nextInt(3)+1;
                                switch(nemico){
                                    case 1:
                                        System.out.println("vuoi difendere il guerriero?: 0=no 1=si");
                                        difesa=sc.nextInt();
                                        switch(difesa){
                                            case 0:guerriero.isAttaccato(danno);break;
                                            case 1:guerriero.isAttaccato(guerriero.difendi(danno));break;
                                            default:System.out.println("Difesa non valida");guerriero.isAttaccato(difesa);break;
                                        }
                                        break;
                                    case 2:
                                        System.out.println("vuoi difendere il mago?: 0=no 1=si");
                                        difesa=sc.nextInt();
                                        switch(difesa){
                                            case 0:mago.isAttaccato(danno);break;
                                            case 1:mago.isAttaccato(mago.difendi(danno));break;
                                            default:System.out.println("Difesa non valida");mago.isAttaccato(difesa);break;
                                        }
                                        break;
                                    case 3:
                                        System.out.println("vuoi difendere l'arciere?: 0=no 1=si");
                                        difesa=sc.nextInt();
                                        switch(difesa){
                                            case 0:arciere.isAttaccato(danno);break;
                                            case 1:arciere.isAttaccato(arciere.difendi(danno));break;
                                            default:System.out.println("Difesa non valida");arciere.isAttaccato(difesa);break;
                                        }
                                        break;
                                }
                            case 2://difesa nemico
                        }
                    case 2://goblin2

                    case 3://orco
                }
                turno=true;
            }

            if((guerriero.getVita()==0) && (mago.getVita()==0) && (arciere.getVita()==0)){
                System.out.println("Hai perso");
                run = false;
            }
            if((goblin1.getVita()==0) && (goblin2.getVita()==0) && (orco.getVita()==0)){
                System.out.println("Hai vinto");
                run = false;
            }
        }

    }
}

//orco attacca mago --> int danno = orco.attacca();
//mago difende --> mago.isAttaccato(mago.difendi(danno));
//mago NO dif --> mago.isAttaccato(danno);