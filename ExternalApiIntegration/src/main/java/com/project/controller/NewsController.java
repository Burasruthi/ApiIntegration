package com.project.controller;


import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.project.service.NewsService;

@RestController
public class NewsController {
	
	@Autowired
	private NewsService newservice;
	
	@GetMapping("/api/news")
	public List<Map<String,Object>> getNews(@RequestParam String q) {
	    return newservice.getNews(q);
	}

}
