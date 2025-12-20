package metier;

import java.util.List;

import dao.Appareil;
import exception.AppareilNotFound;


public interface IGestionAppareil {
	public void ajouterAppareil(Appareil a);
	public void modifierAppareil(Appareil a);
	public void supprimerAppareil(int imei);
	public Appareil rechercherAppareil(int imei) throws AppareilNotFound;
	public List<Appareil> lister();
}
