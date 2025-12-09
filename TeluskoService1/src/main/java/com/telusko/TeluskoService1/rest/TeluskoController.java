package com.telusko.TeluskoService1.rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TeluskoController 
{
	@Autowired
	private Environment env;
	
	@GetMapping("/courseinfo")
	public String getCourseInfo()
	{
		String portNo = env.getProperty("server.port");
		return "Telusko might Start React and DevOps course soon " + portNo ;
	}

}
