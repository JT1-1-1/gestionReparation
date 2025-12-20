package metier;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;

import dao.Reparation;
import exception.ReparationNotFound;

public class GestionReparation implements IGestionReparation{
	private EntityManager em;
	public GestionReparation() {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("GestionReparationApp");
		em = emf.createEntityManager();
	}
	@Override
	public void ajouterReparation(Reparation rep) {
		EntityTransaction tr = em.getTransaction();
		try {
			tr.begin();
			em.persist(rep);
			tr.commit();
		} catch (Exception e) {
			tr.rollback();
			e.printStackTrace();
		}
		
	}
	@Override
	public void modifierReparation(Reparation rep) {
		EntityTransaction tr = em.getTransaction();
		try {
			tr.begin();
			em.merge(rep);
			tr.commit();
		} catch (Exception e) {
			tr.rollback();
			e.printStackTrace();
		}
		
	}
	@Override
	public void annulerReparation(int imei) {
		EntityTransaction tr = em.getTransaction();
		try {
			tr.begin();
			em.remove(rechercherReparation(imei));
			tr.commit();
		} catch (Exception e) {
			tr.rollback();
			e.printStackTrace();
		}
		
		
	}
	@Override
	public Reparation rechercherReparation(int imei) throws ReparationNotFound {
		Reparation rep = em.find(Reparation.class, imei);
		if(rep == null) {
			throw new ReparationNotFound("Reparation Introuvable!");
		}
		return rep;
	}
	@Override
	public List<Reparation> Lister() {
		Query req = em.createQuery("select r from Reparation r");
		return req.getResultList();
	}
	@Override
	public void changerEtat(int imei, String etat) throws ReparationNotFound {
		try {
			Reparation rep = rechercherReparation(imei);
			rep.setEtat(etat);
			modifierReparation(rep);
		} catch (ReparationNotFound e) {
			throw new ReparationNotFound("Reparation Introuvable");
		}
		
	}
	
	
}
