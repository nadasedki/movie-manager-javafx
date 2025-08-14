package utils;

import java.util.List;

import entities.Adjudicataire;

public class Maintestdao {

	public static void main(String[] args) {
		
		List<Adjudicataire>l = TestDAO.findAll();
		for (Adjudicataire i :l){
			System.out.println(i);
		}
		

	}

}
