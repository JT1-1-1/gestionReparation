package metier;

import java.util.List;

import dao.Reparation;
import exception.ReparationNotFound;


public interface IGestionReparation {
	public void ajouterReparation(Reparation rep);
	public void modifierReparation(Reparation rep);
	public void annulerReparation(int imei);
	public Reparation rechercherReparation(int imei) throws ReparationNotFound;
	public List<Reparation> Lister();
	public void changerEtat(int imei,String etat) throws ReparationNotFound;
}
