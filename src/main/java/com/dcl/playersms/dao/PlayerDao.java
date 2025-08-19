package com.dcl.playersms.dao;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;

import com.dcl.playersms.entity.Player;

public class PlayerDao {

	static EntityManagerFactory emf = Persistence.createEntityManagerFactory("mysql-config");

	public static void addPlayer(Player player) {
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();

		et.begin();

		em.persist(player);
		et.commit();

		em.close();

	}

	public static List<Player> displayAllPlayers() {

		EntityManager em = emf.createEntityManager();

		Query query = em.createQuery("FROM Player");

		List<Player> plist = query.getResultList();

		return plist;
	}

	public static Player findById(int id) {
		EntityManager em = emf.createEntityManager();

		Player plist = em.find(Player.class, id);

		return plist;

	}

	public static void updatePlayer(Player player) {
		EntityManager em = emf.createEntityManager();

		EntityTransaction et = em.getTransaction();

		et.begin();

		em.merge(player);
		et.commit();
		em.close();

	}

	public static void deletePlayer(int id) {
		EntityManager em = emf.createEntityManager();

		EntityTransaction et = em.getTransaction();
		et.begin();
	
		Query query = em.createQuery("DELETE Player p WHERE p.id=?1");
		query.setParameter(1, id);
		
		query.executeUpdate();
		et.commit();
	}
}
