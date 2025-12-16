package com.cbit.springmvc_miniproject.controller;

import java.util.List;

import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.Controller;

import com.cbit.springmvc_miniproject.model.CricketPlayer;
import com.cbit.springmvc_miniproject.service.IPlayerService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class DeletePlayer implements Controller {
private IPlayerService iPlayerService;
	public void setiPlayerService(IPlayerService iPlayerService) {
	this.iPlayerService = iPlayerService;
}
	@Override
	public ModelAndView handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {
		String id=request.getParameter("id");
		Integer cid=Integer.parseInt(id);
		int i=iPlayerService.deletePlayerById(cid);
		List<CricketPlayer> cList=iPlayerService.getAllPlayers();
		 ModelAndView mav=new ModelAndView();
		
		 if(i>0) {
			 mav.addObject("cp",cList);
			 mav.setViewName("allplayers");
		 }else {
			 mav.setViewName("failure");
		 }
	
		
		return mav;
	}

}
