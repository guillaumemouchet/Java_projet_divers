package ordinateur;

public class UseOrdinateur {

	public static void main(String[] args) {
		Ordinateur o = new Ordinateur();
		
		Ordinateur.Processeur p = o.new Processeur();
		System.out.println(p);
	}
}
