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

public class Notif_service {
/*
CREATE TABLE SeriePref (
    idSP NUMBER generated always as Identity (Start with 1 increment by 1 ) NOT NULL ,
    idU varchar(50) NOT NULL,
    idS varchar(50) NOT NULL,
    PRIMARY KEY (idSP),
    FOREIGN KEY (idU) REFERENCES Utilisateur(idU),
    FOREIGN KEY (idS) REFERENCES Serie(idS)
);*/
	
public static List<Serie> s=serieDao.getSeriePref(LoginUserController.user.getId());
	
	
	public static List<Notification> n=new ArrayList<>();
	 public static boolean isDateBetweenYesterdayAndTomorrow(Date date) {
	      Calendar yesterday = Calendar.getInstance();
	      yesterday.add(Calendar.DATE, -3);
	      
	      Calendar today = Calendar.getInstance();
	      today.add(Calendar.DATE, 1);
	      
	      Calendar targetDate = Calendar.getInstance();
	      targetDate.setTime(date);
	      
	      if(targetDate.after(yesterday) && targetDate.before(today)) {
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
	 
	/*public static List<Notification> listnotif2(){
		for (Serie se:s) {
			//Saison sa= saisonDao.getSaisonByShowetNum(se, se.getNbSaison());
			List<Episode> e =saisonDao.getSaisonByShowetNum(se, se.getNbSaison()).getEpisodes();
			for(Episode ep : e) {
				Notification no= new Notification("name",  2, null,4);
				
			
				n.add(no);
			}
		}
		return  n;
				
		
	}*/
	/*
	public static List<Episode> listnotif2(){
		
		
		List<Episode>le=new ArrayList<>();
		Episode s=new Episode();
		s.setNum(20000);
		s.setId(1);
		s.setNote(8);
		s.setNbVotant(20000);
		s.setVue(500000);
	
		Episode s1=new Episode();
		s1.setNum(3);
		s1.setId(2);
		s1.setNote(8);
		s1.setNbVotant(20000);
		s1.setVue(500000);
	
		Episode s2=new Episode();
		s2.setNum(7);
		s2.setId(3);
		s2.setNote(8);
		s2.setNbVotant(20000);
		s2.setVue(500000);
		
		Episode s3=new Episode();
		s3.setNum(4);
		s3.setNote(8);
		s3.setId(4);
		s3.setNbVotant(20000);
		s3.setVue(500000);

		Episode s4=new Episode();
		s4.setNum(4);
		s4.setNote(8);
		s4.setId(5);
		s4.setNbVotant(20000);
		s4.setVue(500000);
		
		Episode s5=new Episode();
		s5.setNum(2);
		s5.setNote(8);
		s5.setNbVotant(20000);
		s5.setVue(500000);
		s5.setId(6);

		le.add(s5);
		le.add(s4);
		le.add(s3);
		le.add(s2);
		le.add(s1);
		le.add(s);
			//Saison sa= saisonDao.getSaisonByShowetNum(se, se.getNbSaison());
			//List<Episode> e =saisonDao.getSaisonByShowetNum(se, se.getNbSaison()).getEpisodes();
		
			//e.get(1).getEpisodes();
			for(Episode ep :le) {
				//Notification no= new Notification("name",  2,4);
				
			
				n.add(ep);
			}
		
		return  n;
				
		
	}*/
	
}
