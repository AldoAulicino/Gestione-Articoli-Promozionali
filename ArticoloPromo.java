//Aldo Aulicino
public class ArticoloPromo extends articolo {
	private int sconto;
	public ArticoloPromo(String codice_breve,String codice_a_barre,String descrizione,double prezzo,int sconto) {
		super(codice_breve,codice_a_barre,descrizione,prezzo);
		this.sconto=sconto;
	}
	public double getprezzofinale() {
		return (super.Getprezzo()-(super.Getprezzo()*sconto/100));
	}
}
