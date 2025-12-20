package metier;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;

import dao.Reparateur;
import dao.Reparation;
import exception.ReparateurNotFound;
import exception.ReparationNotFound;

public class GestionReparateur implements IGestionReparateur{
	private EntityManager em;
	public GestionReparateur() {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("GestionReparationApp");
		em = emf.createEntityManager();
	}
	@Override
	public List<Reparateur> lister() {
		Query req = em.createQuery("select r from Reparateur r");
		return req.getResultList();
	}
	@Override
	public Reparateur rechercherReparateur(String cin) throws ReparateurNotFound {
		Reparateur reparateur = em.find(Reparateur.class, cin);
		if(reparateur == null) {
			throw new ReparateurNotFound("Reparateur Introuvable!");
		}
		return reparateur;
	}
	@Override
	public void supprimerReparateur(String cin) {
		EntityTransaction tr = em.getTransaction();
		try {
			tr.begin();
			em.remove(rechercherReparateur(cin));
			tr.commit();
		} catch (Exception e) {
			tr.rollback();
			e.printStackTrace();
		}
		
	}
	@Override
	public void modifierReparateur(Reparateur reparateur) {
		EntityTransaction tr = em.getTransaction();
		try {
			tr.begin();
			em.merge(reparateur);
			tr.commit();
		} catch (Exception e) {
			tr.rollback();
			e.printStackTrace();
		}
		
	}
	@Override
	public void ajouterReparateur(Reparateur reparateur) {
		EntityTransaction tr = em.getTransaction();
		try {
			tr.begin();
			em.persist(reparateur);
			tr.commit();
		} catch (Exception e) {
			tr.rollback();
			e.printStackTrace();
		}
		
	}
}
