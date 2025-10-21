//Aldo Aulicino
public class articolo {
private String codice_breve;
private String codice_a_barre;
private String descrizione;
protected double prezzo;
public articolo(String codice_breve,String codice_a_barre,String descrizione,double prezzo) {
	this.codice_breve=codice_breve;
	this.codice_a_barre=codice_a_barre;
	this.descrizione=descrizione;
	this.prezzo=prezzo;
}
public String Getcodici() {
	return (codice_breve+codice_a_barre);
}
public String Getdescrizione() {
	return descrizione;
}
public double Getprezzo() {
	double iva;
	iva=(prezzo*22/100)+prezzo;
	return iva;
}
}
