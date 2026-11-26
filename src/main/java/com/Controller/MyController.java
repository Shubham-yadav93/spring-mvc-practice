package com.Controller;

import javax.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.SessionAttribute;
import org.springframework.web.bind.annotation.SessionAttributes;
import org.springframework.web.servlet.ModelAndView;
	
@Controller   // @Controller = this class will handle web requests.

@SessionAttributes(value = {"name", "id", "dep"})
public class MyController {
	@RequestMapping("/hello")	
	public String hello() {
		return "hello";
	}
	
	@RequestMapping("/model")  //* @RequestMapping = this URL will call this method.
	public String handle(Model model) { // Model is interface  and model is object which is created by spring internally 
		model.addAttribute("name","Abs");  // addAttribut take argument as key value pair 
		model.addAttribute("id",101);
		
		return "home";
	}
	
	
	@RequestMapping("/modelmap")
	public String handle2(ModelMap model) { // ModelMap is class which is extend LinkedHashMap   and model is object which is created by spring internally 
		model.addAttribute("name","Abs");  // addAttribut take argument as key value pair 
		model.addAttribute("id",101);
		model.addAttribute("dep", "comps");
		
		return "stdProfile";
	}
	
	
	@RequestMapping("/mnv")
	public ModelAndView handle3(ModelAndView model) { // ModelMap is class which is extend LinkedHashMap   and model is object which is created by spring internally 
		model.addObject("name","Abs");  // addAttribut take argument as key value pair 
		model.addObject("id",101);
		model.setViewName("std");
		
		return model;
	}
	
	@RequestMapping("/register")
	public String reg() {
		return "register";
	}
	
	
	@RequestMapping("/data")
	public String data(@ModelAttribute Student std  ){
		System.out.println(std.getDept() + " " + std.getName());
		return "suscess";
	}
	
	
	@RequestMapping("/login")
	public String login( ) {
		
		return "login";
	}
	
	@RequestMapping("/home")
	public String home(@ModelAttribute loginUser user, HttpSession session  ) {
		
		
		session.setAttribute("username", user.getUserName());   // in annotation @SessionAttribute(value = "username")  
		session.setAttribute("passward", user.getPassward());  // in @SessionAttribute(value = "passward")
		
		return "home";
	}
	
	
	
	@RequestMapping("/cart")
	public String cart(@SessionAttribute(value = "username") String userName ,@SessionAttribute(value = "passward") String pass ) {
		System.out.println(userName +" "+ pass );
		return "cart";
	}
	
	
//	@RequestMapping("/session")
//	public String sessionCheck(@SessionAttribute(value = "username") String userName) {
//		
//		System.out.println(userName);
//		
//		
//		return "session";
//	}
//	
	
	
	@RequestMapping("/checkHttpSession")
	public String checkHttpSession(HttpSession session) {
	    // get value from session and change into String
	    String name = (String) session.getAttribute("name");
	    Integer id = (Integer) session.getAttribute("id");
        String dep = (String) session.getAttribute("dep");
	    
	    
	    // print value in terminal
	    System.out.println("Name from HttpSession : " + name);
	    System.out.println("id from HttpSession : " + id);
	    System.out.println("dep from HttpSession : " + dep);
	    return "hello";
	}
	
	@RequestMapping("/checkSessionAttribute")
	public String checkSessionAttribute(@SessionAttribute(value = "name") String name,
	                                    @SessionAttribute(value = "id") Integer id,
	                                    @SessionAttribute(value = "dep") String dep) {
	    // print all values in terminal
	    System.out.println("Name from @SessionAttribute : " + name);
	    System.out.println("Id from @SessionAttribute : " + id);
	    System.out.println("Dep from @SessionAttribute : " + dep);
	    return "hello";
	}
	
	
	
	
	
	
	/*
	 * Difference between @SessionAttributes and @SessionAttribute
	 *
	 * 1. @SessionAttributes :
	 * - It is used at class level.
	 * - It is used to save value in session.
	 * - It takes value from Model, ModelMap or ModelAndView and puts it in session.
	 * - Example : @SessionAttributes(value = {"name", "id", "dep"})
	 * - Here name, id, dep will stay in session for many requests.
	 *
	 * 2. @SessionAttribute :
	 * - It is used at method parameter level.
	 * - It is used to read value from session.
	 * - It does not save anything, it only takes already saved value from session.
	 * - Example : @SessionAttribute(value = "name") String name
	 * - Here name value will come from session.
	 *
	 * In short :
	 * @SessionAttributes = to put value in session.
	 * @SessionAttribute = to get value from session.
	 */
	
	
	
	
	@RequestMapping("/coming")
	public String coming() {
	    // when user opens /coming URL, home page will open
	    return "home";
	}
	
	
	@RequestMapping("/coming2")
	public String coming3() {
	    // when user opens /coming URL, home page will open
	    return "home";
	}
	
}
