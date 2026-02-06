package com.security.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SecurityController {
	
	
	//when you are security dependency add  in pom.xml bydefault "http basic authentication" is enabled.
	//username is user and password is printed in console.
	
	//every time new pwd is generated on cpnsole to overide the drawback we are using "proprtiesfile authentication
	
	//we have one drawback in apllication credintials that is only one user can access our application.
	
	//To overcome drawback we using INMEMORY Authentication means ceditinals are passed throgh programatically.
	
	
	/*we can access the security api in 3 ways
	1.from browser 
	2.from postman
	3.api to api call means consumer api accesssing the security producer api */
	
	
	
	@GetMapping("/msg")
	public String msg() {
		
		return "Hi Security";
	}
	
	@GetMapping("/greet")
	public String greet() {
		
		return "Good Morning.....";
	}
	

}
