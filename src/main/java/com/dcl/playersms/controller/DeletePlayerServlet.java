package com.dcl.playersms.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.dcl.playersms.dao.PlayerDao;

@WebServlet("/delete-player")
public class DeletePlayerServlet extends HttpServlet{
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		int id = Integer.parseInt(req.getParameter("PlayerId"));
		
		PlayerDao.deletePlayer(id);
		
		resp.sendRedirect("display-all-players");
	}

}
