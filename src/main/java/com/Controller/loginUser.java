package com.Controller;

public class loginUser {
	
	private String userName; //  name="userName" in jsp 
	private String passward;  // name="passward" in jsp
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;  
	}
	public String getPassward() {
		return passward;
	}
	public void setPassward(String passward) {
		this.passward = passward;
	}
	

//	In login.jsp and whatever jsp page if we  pass data from view page to java bakckend then
//	in class field name and in jsp file name attribute must be same 
//	
//	<form method="post" action="home">
//	<label for="name">Name: </label>
//	<input type="text" id="name"  name="userName" placeholder="Enter your name"></input>
//	<br>
//	<label for="password">password: </label>
//	<input type="text" id="password"  name="passward" placeholder="Enter your Password"></input>
//	
	
}
