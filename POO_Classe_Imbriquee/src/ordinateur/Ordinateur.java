package ordinateur;

public class Ordinateur {

	public class Processeur	{
		Processeur()
		{
			marque = "Asus";
			vitesse = 10.2;
		}
		@Override
		public String toString()
		{
			return "Processeur [marque=" + marque + ", vitesse=" + vitesse + "]";

		}
		
		
		String marque;


		Double vitesse; //En mb/s
	}
}
