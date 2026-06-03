package com.tka.june_01;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class PlayerDao {

	@Autowired
	SessionFactory sf;

	public boolean addPlayer(Player player) {
		Session ssn = sf.openSession();
		Transaction tx = ssn.beginTransaction();

		Object save = ssn.save(player);

		tx.commit();
		ssn.close();

		return save != null;
	}

	public Player getPlayerByID(int id) {
	    Session ssn = sf.openSession();
	    Player obj = ssn.get(Player.class, id);
	    ssn.close();
	    return obj;
	}

	public List<Player> getallPlayer() {
	    Session ssn = sf.openSession();
	    List<Player> list = ssn.createQuery("from Player", Player.class).list();
	    ssn.close();
	    return list;
	}

	public Player updatePlayer(int id, Player updatedPlayer) {
		Session ssn = sf.openSession();
		Transaction tx = null;

		try {
			tx = ssn.beginTransaction();

			// Step 1: Fetch existing player by ID
			Player existing = ssn.get(Player.class, id);

			if (existing == null) {
				System.out.println("Player with ID " + id + " not found.");
				return null;
			}

			existing.setName(updatedPlayer.getName());
			existing.setTeamname(updatedPlayer.getTeamname());
			existing.setCategory(updatedPlayer.getCategory());
			existing.setScore(updatedPlayer.getScore());
			existing.setWicket(updatedPlayer.getWicket());
			ssn.merge(existing);
			tx.commit();

			System.out.println("Player updated ");
			return existing;

		} catch (Exception e) {
			if (tx != null)
				tx.rollback();
			e.printStackTrace();
			return null;

		} finally {
			ssn.close();
		}

	}

	public ArrayList<Player> getallBatsmanPlayer() {

		Session ssn = sf.openSession();
		Query<Player> query = ssn.createQuery("from Player where role = :role", Player.class);
		query.setParameter("role", "Batsman");
		ArrayList<Player> players = new ArrayList<>(query.getResultList());
		ssn.close();
		return players;
	}

	public ArrayList<Player> getallBowlerPlayer() {
		Session ssn = sf.openSession();
		Query<Player> query = ssn.createQuery("from Player where role = :role", Player.class);
		query.setParameter("role", "Bowler");
		ArrayList<Player> players = new ArrayList<>(query.getResultList());
		ssn.close();
		return players;

	}

	public ArrayList<Player> getallPlayerByTeam(String teamName) {

		Session ssn = sf.openSession();
		Query<Player> query = ssn.createQuery("from Player where teamname= :teamname", Player.class);
		query.setParameter("teamname", "teamName");
		ArrayList<Player> players = new ArrayList<>(query.getResultList());
		ssn.close();
		return players;

	}

	public Player gethighScore() {
		Session ssn = sf.openSession();
		Player player = ssn.createQuery("from Player order by score desc", Player.class).setMaxResults(1)
				.uniqueResult();

		ssn.close();
		return player;
	}

	public Player gethighWicket() {

		Session ssn = sf.openSession();
		Player player = ssn.createQuery(" from Player order by wicket desc ", Player.class).setMaxResults(1)
				.uniqueResult();
		ssn.close();
		return player;
	}

	public boolean deletePlayerById(int id) {
		Session ssn = sf.openSession();
		Transaction tx = ssn.beginTransaction();
		Player player = ssn.get(Player.class, id);
		if (player != null) {
			ssn.delete(player);
			tx.commit();
			ssn.close();
			return true;
		} else {
			tx.rollback();
			ssn.close();
			return false;
		}

	}

	public boolean deletePlayerByTeamName(String teamName) {
		Session ssn = sf.openSession();
		Transaction tx = ssn.beginTransaction();
		Query<Player> query = ssn.createQuery("from Player where teamname = :teamname", Player.class);
		List<Player> players = query.setParameter("teamname", teamName).getResultList();
		if (players.isEmpty()) {
			ssn.close();
			return false;
		}

		for (Player player : players) {
			ssn.delete(player);
		}
		tx.commit();
		ssn.close();
		return true;
	}

	public List<Player> getthreehighScore() {
		Session ssn = sf.openSession();
		List<Player> resultList = ssn.createQuery("from Player order by score desc", Player.class).setMaxResults(3)
				.getResultList();
		ssn.close();
		return resultList;
	}

	public List<Player> getallrounder() {
		Session ssn = sf.openSession();
		Query<Player> query = ssn.createQuery(
			    "from Player where lower(role) = :role", Player.class
			);
			query.setParameter("role", "allrounder");
		List<Player> players = query.getResultList();
		ssn.close();
		return players;
	}

	public Player updateName(int id, String name) {

	    Session ssn = sf.openSession();
	    Transaction tx = ssn.beginTransaction();

	    Player player = ssn.get(Player.class, id);

	    if (player == null) {
	        ssn.close();
	        return null;
	    }

	    player.setName(name);

	    ssn.update(player);

	    tx.commit();
	    ssn.close();

	    return player;
	}

}
