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

@WebServlet("/find-by-id")
public class FindByIDServlet extends HttpServlet{

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

		int id = Integer.parseInt(req.getParameter("PlayerId"));
		
		Player players = PlayerDao.findById(id);
	
		
		req.setAttribute("found", players);
		req.getRequestDispatcher("updatePlayer.jsp")
		.forward(req, resp);
		
		
	}
}
