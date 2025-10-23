package src;

class Auto {
	private String markaAuto;
	private int GodisteAuto;
	private float snagaMotora;
	private Boolean prodato;
	private float Kubikaza;
	private Boolean registrovano;
	private static int brojProdatih = 0;
	public Auto(String markaAuto, int godisteAuto, float snagaMotora, Boolean prodato, float kubikaza,
			Boolean registrovano) {
		super();
		this.markaAuto = markaAuto;
		this.GodisteAuto = godisteAuto;
		this.snagaMotora = snagaMotora;
		this.prodato = prodato;
		this.Kubikaza = kubikaza;
		this.registrovano = GodisteAuto < 2000 ? false : registrovano;
		if (prodato) 
			brojProdatih++;
		
	}
	public String getMarkaAuto() {
		return markaAuto;
	}
	public void setMarkaAuto(String markaAuto) {
		this.markaAuto = markaAuto;
	}
	public int getGodisteAuto() {
		return GodisteAuto;
	}
	public void setGodisteAuto(int godisteAuto) {
		if (godisteAuto >= 2025) {
			System.out.println("jos nismo stigli do te godine");
			return;
		} this.GodisteAuto = godisteAuto;
		if (godisteAuto < 1985) 
			this.registrovano = false;	
	}
	
	public float getSnagaMotora() {
		return snagaMotora;
	}
	public void setSnagaMotora(float snagaMotora) {
		this.snagaMotora = snagaMotora;
	}
	public Boolean getProdato() {
		return prodato;
	}
	public void setProdato(Boolean prodato) {
		if (this.prodato != prodato && prodato)
			brojProdatih++;
		this.prodato = prodato;
	}
	public float getKubikaza() {
		return Kubikaza;
	}
	public void setKubikaza(float kubikaza) {
		Kubikaza = kubikaza;
	}
	public Boolean getRegistrovano() {
		return registrovano;
	}
	public void setRegistrovano(Boolean registrovano) {
		this.registrovano = registrovano;
	}
	public static int getBrojProdatih() {
		return brojProdatih;
	}

	public boolean mozeLiSeRegistrovati() {
		
	}
	public static void koeficientZaGodiste(int godiste) {
	}

	public float cijenaRegistracije() {
	}
	public static void setBrojProdatih(int brojProdatih) {
		Auto.brojProdatih = brojProdatih;
	}
	
	
	
	
	
}
public class TestAuto {

	

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
