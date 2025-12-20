package metier;

import java.util.List;

import dao.Reparateur;
import exception.ReparateurNotFound;


public interface IGestionReparateur {
	public List<Reparateur> lister();
	public Reparateur rechercherReparateur(String cin) throws ReparateurNotFound;
	public void supprimerReparateur(String cin);
	public void modifierReparateur(Reparateur reparateur);
	public void ajouterReparateur(Reparateur reparateur);
}
