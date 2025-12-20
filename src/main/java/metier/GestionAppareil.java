package metier;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;

import dao.Appareil;
import dao.Client;
import exception.AppareilNotFound;
import exception.ClientNotFound;

public class GestionAppareil implements IGestionAppareil{
	private EntityManager em;
	public GestionAppareil() {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("GestionReparationApp");
		em = emf.createEntityManager();
	}
	@Override
	public void ajouterAppareil(Appareil a) {
		EntityTransaction tr = em.getTransaction();
		try {
			tr.begin();
			em.persist(a);
			tr.commit();
		} catch (Exception e) {
			tr.rollback();
			e.printStackTrace();
		}
		
	}
	@Override
	public void modifierAppareil(Appareil a) {
		EntityTransaction tr = em.getTransaction();
		try {
			tr.begin();
			em.merge(a);
			tr.commit();
		} catch (Exception e) {
			tr.rollback();
			e.printStackTrace();
		}
		
	}
	@Override
	public void supprimerAppareil(int imei) {
		EntityTransaction tr = em.getTransaction();
		try {
			tr.begin();
			em.remove(rechercherAppareil(imei));
			tr.commit();
		} catch (Exception e) {
			tr.rollback();
			e.printStackTrace();
		}
		
	}
	@Override
	public Appareil rechercherAppareil(int imei) throws AppareilNotFound {
		Appareil app = em.find(Appareil.class, imei);
		if(app == null) {
			throw new AppareilNotFound("Appareil Introuvable!");
		}
		return app;
	}
	@Override
	public List<Appareil> lister() {
		Query req = em.createQuery("select a from Appareil a");
		return req.getResultList();
	}
	
}
