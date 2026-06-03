package com.tka.june_01;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PlayerService {

	@Autowired
	PlayerDao playDao;
	
	
	// add player 
	public  boolean  addPlayer(Player player) {
				return  playDao.addPlayer(player);
	}


    // get player by id 
	public Player getPlayerByID(int id) {
		return playDao.getPlayerByID(id);
		
	}


    // get all player 
	public List<Player> getallPlayer() {
	
		return playDao.getallPlayer();
	}

    
	// update player 
	public Player updatePlayer(int id, Player updatedPlayer) {
	     
		return playDao.updatePlayer(id , updatedPlayer);
	}




//	  Create REST API to fetch all Batsman Players. 

	public ArrayList<Player> getallBatsmanPlayer() {
		
		return playDao.getallBatsmanPlayer();
	}


	public ArrayList<Player> getallBowlerPlayer() {
		// TODO Auto-generated method stub
		return playDao.getallBowlerPlayer();
	}




	public ArrayList<Player> getallPlayerByTeam(String teamName) {
		// TODO Auto-generated method stub
		return playDao.getallPlayerByTeam(teamName);
	}


	public Player gethighScore() {
		// TODO Auto-generated method stub
		return playDao.gethighScore();
	}


	public Player gethighWicket() {
		
		return playDao.gethighWicket();
	}


	public boolean deletePlayerById(int id) {
		return playDao.deletePlayerById(id);
	}


	public boolean deletePlayerByTeamName(String teamName) {
		
		return playDao.deletePlayerByTeamName(teamName);
	}


	public List<Player> getthreehighScore() {
		
		return playDao.getthreehighScore();
	}


	public List<Player> getallrounder() {
		
		return playDao.getallrounder();
	}


	public Player updateName(int id, String name) {
		// TODO Auto-generated method stub
		return playDao.updateName(id,name);
	}
	
	
}
