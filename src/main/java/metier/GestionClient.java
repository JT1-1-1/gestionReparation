package metier;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;

import dao.Client;
import dao.Reparateur;
import exception.ClientNotFound;
import exception.ReparateurNotFound;

public class GestionClient implements IGestionClient{
	private EntityManager em;
	public GestionClient() {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("GestionReparationApp");
		em = emf.createEntityManager();
	}
	@Override
	public void ajouterClient(Client cl) {
		EntityTransaction tr = em.getTransaction();
		try {
			tr.begin();
			em.persist(cl);
			tr.commit();
		} catch (Exception e) {
			tr.rollback();
			e.printStackTrace();
		}
		
	}
	@Override
	public List<Client> listerClient() {
		Query req = em.createQuery("select c from Client c");
		return req.getResultList();
	}
	@Override
	public Client rechercherClient(String cin) throws ClientNotFound {
		Client cl = em.find(Client.class, cin);
		if(cl == null) {
			throw new ClientNotFound("Client Introuvable!");
		}
		return cl;
	}
	@Override
	public void supprimerClient(String cin) {
		EntityTransaction tr = em.getTransaction();
		try {
			tr.begin();
			em.remove(rechercherClient(cin));
			tr.commit();
		} catch (Exception e) {
			tr.rollback();
			e.printStackTrace();
		}
		
	}
	@Override
	public void modifierClient(Client cl) {
		EntityTransaction tr = em.getTransaction();
		try {
			tr.begin();
			em.merge(cl);
			tr.commit();
		} catch (Exception e) {
			tr.rollback();
			e.printStackTrace();
		}
		
	}
	
}
