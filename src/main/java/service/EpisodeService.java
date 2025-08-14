package service;

import dao.episodeDao;
import entities.Episode;

public class EpisodeService {

	public static Episode AddVue(Episode ep) {
		return episodeDao.addVue(ep);
		
	}

}
