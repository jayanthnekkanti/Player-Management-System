package com.dcl.playersms.controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.dcl.playersms.dao.PlayerDao;
import com.dcl.playersms.entity.Player;

@WebServlet("/display-all-players")
public class DisplayAllPlayers extends HttpServlet{

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		List<Player> player = PlayerDao.displayAllPlayers();
		
		req.setAttribute("players", player);
		req.getRequestDispatcher("displayallpalyer.jsp")
		.forward(req, resp);
		
		
		
	}
}
