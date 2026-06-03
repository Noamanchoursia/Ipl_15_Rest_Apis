package com.tka.june_01;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PlayerController {

	@Autowired
	PlayerService playService;

	@GetMapping("/")
	public String start() {

		return "Welcome to IPL Projetc";

	}
    //1
	@PostMapping("/")
	public String addPlayer(@RequestBody Player player) {

		if (playService.addPlayer(player)) {
			return " Player is adde ";

		} else {
			return "Somethig Went Wrong ";
		}

	}
    //2
	@GetMapping("/getibyID/{id}")
	public Player getPlayerByID(@PathVariable int id) {

		Player p = playService.getPlayerByID(id);

		return p;
	}
    //3
	@GetMapping("/get-all")
	public List<Player> getallPlayer() {

		List<Player> p = playService.getallPlayer();

		return p;
	}
    //4
	@PutMapping("/update/{id}")
	public Player updatePlayer(@PathVariable int id, @RequestBody Player updatedPlayer) {
		Player player = null;
		player = playService.updatePlayer(id, updatedPlayer);

		return player;
	}
    //5
	@PutMapping("/update/{id}/{name}")
	public String updatePlayer(@PathVariable int id, @PathVariable String name) {
		Player player = null;
		player = playService.updateName(id, name);
		if(player != null) {
			return "player updated ";
		}else {

		return "something wrong  ";}
	}

    //6
	@GetMapping("/get-batsamans")
	public ArrayList<Player> getallBatsmanPlayer() {

		ArrayList<Player> li = new ArrayList<>();

		li = playService.getallBatsmanPlayer();

		return li;
	}

    // 7
	@GetMapping("/get-bowler")
	public ArrayList<Player> getallBowlerPlayer() {

		ArrayList<Player> li = new ArrayList<>();

		li = playService.getallBowlerPlayer();

		return li;
	}
	
	//8
	@GetMapping("/get-playerByTeam/{teamName}")
	public ArrayList<Player> getallPlayerByTeam(@PathVariable String teamName) {

		ArrayList<Player> li = new ArrayList<>();

		li = playService.getallPlayerByTeam(teamName);

		return li;
	}

	
//	9 Create REST API to fetch highest score Player. 
	@GetMapping("/get-highScore-player")
	public Player gethighScore() {

		return   playService.gethighScore();		
	}
	
	
	
	
//	10. Create REST API to fetch highest wicket Player. 
	
	
	@GetMapping("/get-highWicket-player")
	public Player gethighWicket() {

		return   playService.gethighWicket();		
	}

    
//	11. Create REST API to delete Player by id. 
	
	@DeleteMapping("/delete-playerByID/{id}")
	public String  deletePlayerById(@PathVariable int id) {

		 boolean status = playService.deletePlayerById(id);		
		 
	    return status ? "Player deleted successfully" : "Player not found"; 
	}
	
	
	
//	12. Create REST API to delete Players by teamName.
	@DeleteMapping("/delete-playerByteam/{teamname}")
	public String  deletePlayerByTeamName(@PathVariable String teamName) {

		 boolean status = playService.deletePlayerByTeamName(teamName);		
		 
	    return status ? "Player deleted successfully" : "Player not found"; 
	}
	
//	14. Create REST API to fetch top 3 highest score Players. 
	@GetMapping("/get-threehighScore-player")
	public List<Player> getthreehighScore() {

		return   playService.getthreehighScore();		
	}
//	15. Create REST API to fetch all-rounder Players (score > 500 and wickets > 20). 
    
	@GetMapping("/get-allrounder-player")
	public List<Player> getallrounder() {

		return   playService.getallrounder();		
	}
	
	

}
