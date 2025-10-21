//Aldo Aulicino
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
public class main_AldoAulicino {

	public static void main(String[] args) throws IOException {
		InputStreamReader input = new InputStreamReader(System.in);
	    BufferedReader tastiera = new BufferedReader(input);
	    //Variabili------------
	    String codice_breve;
	    String codice_a_barre;
	    String descrizione;
	    double prezzo;
	    int sconto=0;
	    //--------------------
	    articolo a1[]=new articolo [3];         //creazione due oggetti
	    ArticoloPromo a2[]=new ArticoloPromo[3];
	  //Vettore di oggetti ArticoloPromo
	    for(int i=0;i<3;i++) {
	    	System.out.println("inserisci il codice breve del "+(i+1)+"° articolo promo");
	    	codice_breve=(tastiera.readLine());
	    	System.out.println("inserisci il codice a barre del "+(i+1)+"° articolo promo");
	    	codice_a_barre=(tastiera.readLine());
	    	System.out.println("inserisci la descrizione del "+(i+1)+"° articolo promo");
	    	descrizione=(tastiera.readLine());
	    	System.out.println("inserisci il prezzo del "+(i+1)+"° articolo promo ");
	    	prezzo=Double.valueOf(tastiera.readLine());
	    	do{
	    	System.out.println("inserisci lo sconto del "+(i+1)+"° articolo promo");
	    	sconto=Integer.valueOf(tastiera.readLine());
	    	}while(sconto>100); //controllo se si inserisce uno sconto maggiore di 100
	    	a2[i]=new ArticoloPromo(codice_breve,codice_a_barre,descrizione,prezzo,sconto);
	    }
	    //Vettore di oggetti Articolo
	    for(int i=0;i<3;i++) {
	    	System.out.println("inserisci il codice breve del "+(i+1)+"° articolo");
	    	codice_breve=(tastiera.readLine());
	    	System.out.println("inserisci il codice a barre del "+(i+1)+"° articolo");
	    	codice_a_barre=(tastiera.readLine());
	    	System.out.println("inserisci la descrizione del"+(i+1)+"° articolo");
	    	descrizione=(tastiera.readLine());
	    	System.out.println("inserisci il prezzo del "+(i+1)+"° articolo");
	    	prezzo=Double.valueOf(tastiera.readLine());
	    	a1[i]=new articolo(codice_breve,codice_a_barre,descrizione,prezzo);
	    }
	}
}
