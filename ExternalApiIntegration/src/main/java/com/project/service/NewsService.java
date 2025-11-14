package com.project.service;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class NewsService {
	 private final String API_KEY = "e18f61602ee9495f8cfd4c9aa24993f5";

	@Autowired
	private RestTemplate restTemplate;
	
	
	  public List<Map<String, Object>> getNews(String query) {
	        String url = "https://newsapi.org/v2/everything?q="+query+"&apiKey="+API_KEY;
	        Map<String, Object> response = restTemplate.getForObject(url, Map.class);
	        return (List<Map<String, Object>>) response.get("articles");
	    }

}
