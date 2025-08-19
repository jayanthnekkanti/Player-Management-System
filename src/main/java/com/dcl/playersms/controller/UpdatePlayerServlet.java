package com.dcl.playersms.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.dcl.playersms.dao.PlayerDao;
import com.dcl.playersms.entity.Player;

@WebServlet("/update-by-id")
public class UpdatePlayerServlet extends HttpServlet {
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		int id = Integer.parseInt(req.getParameter("id"));
		
		String title = req.getParameter("title");
		
		int age = Integer.parseInt(req.getParameter("age"));
		
		int salary = Integer.parseInt(req.getParameter("salary"));
		
		String team = req.getParameter("team");
		
		String nationality = req.getParameter("nationality");
		
		Player player = new Player();
		
		player.setId(id);
		player.setTitle(title);
		player.setAge(age);
		player.setSalary(salary);
		player.setTeam(team);
		player.setNationality(nationality);
		
		PlayerDao.updatePlayer(player);
		
		resp.sendRedirect("display-all-players");
		
	}

}
