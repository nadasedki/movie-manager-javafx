package service;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;


import dao.saisonDao;
import dao.serieDao;
import entities.Episode;
import entities.Notification;
import entities.Saison;
import entities.Serie;
import projetjava.netflix.LoginUserController;

public class Planning_service {

	
//public static List<Serie> s=serieDao.getSeriePref(LoginUserController.user.getId());
	public static List<Serie> s=new ArrayList<>();
	
	public static List<Notification> n=new ArrayList<>();
	 public static boolean isDateBetweenYesterdayAndTomorrow(Date date) {
	      Calendar today = Calendar.getInstance();
	      today.add(Calendar.DATE, 0);
	      
	      Calendar targetDate = Calendar.getInstance();
	      targetDate.setTime(date);
	      
	      if(targetDate.after(today)) {
	         return true;
	      } else {
	         return false;
	      }
	   }
	 
	public static List<Notification> listnotif(){
		for (Serie se:s) {
			//Saison sa= saisonDao.getSaisonByShowetNum(se, se.getNbSaison());
			List<Episode> e =saisonDao.getSaisonByShowetNum(se, se.getNbSaison()).getEpisodes();
			for(Episode ep : e) {
				Notification no= new Notification(se.getNom(),  se.getNbSaison(), ep,ep.getNum());
				
			
				n.add(no);
			}
		}
		return  n.stream().filter(x-> isDateBetweenYesterdayAndTomorrow(x.getEpi().getDat_diff())).collect(Collectors.toList());
				
		
	}
	 

	
	public static List<Notification> listnotif2(){
		
		
		//List<Notification>le=new ArrayList<>();
		
		Episode s=new Episode();
		s.setNum(20000);
		s.setId(1);
		s.setNote(8);
		s.setNbVotant(20000);
		s.setVue(500000);
		Notification n0=new Notification("serie1", 3, s, s.getNum());
		
		Episode s1=new Episode();
		s1.setNum(3);
		s1.setId(2);
		s1.setNote(8);
		s1.setNbVotant(20000);
		s1.setVue(500000);
		Notification n1=new Notification("serie1", 5, s, s.getNum());
		Episode s2=new Episode();
		s2.setNum(7);
		s2.setId(3);
		s2.setNote(8);
		s2.setNbVotant(20000);
		s2.setVue(500000);
		Notification n2=new Notification("serie1", 7, s, s.getNum());
		Episode s3=new Episode();
		s3.setNum(4);
		s3.setNote(8);
		s3.setId(4);
		s3.setNbVotant(20000);
		s3.setVue(500000);
		Notification n3=new Notification("serie1", 1, s, s.getNum());
		Episode s4=new Episode();
		s4.setNum(4);
		s4.setNote(8);
		s4.setId(5);
		s4.setNbVotant(20000);
		s4.setVue(500000);
		Notification n4=new Notification("serie1", 3, s, s.getNum());
		Episode s5=new Episode();
		s5.setNum(2);
		s5.setNote(8);
		s5.setNbVotant(20000);
		s5.setVue(500000);
		s5.setId(6);
		Notification n5=new Notification("serie1", 9, s, s.getNum());
		n.add(n5);
		n.add(n4);
		n.add(n3);
		n.add(n2);
		n.add(n1);
		n.add(n0);
			
			
		
		return  n;
				
		
	}
	
}
