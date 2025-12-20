package metier;

import java.util.List;

import dao.Client;
import exception.ClientNotFound;

public interface IGestionClient {
	public void ajouterClient(Client cl);
	public List<Client> listerClient();
	public Client rechercherClient( String cin) throws ClientNotFound ;
	public void supprimerClient(String cin);
	public void modifierClient(Client cl );
}
