package com.training.action;

import javax.servlet.http.HttpSession;

import org.apache.struts2.ServletActionContext;
import org.springframework.beans.factory.annotation.Autowired;

import com.opensymphony.xwork2.ActionSupport;
import com.opensymphony.xwork2.ModelDriven;
import com.training.model.User;
import com.training.service.UserService;

import lombok.Data;

@Data
public class LoginAction extends ActionSupport implements ModelDriven<User> {

	// to save User in Model
	private User user = new User();

	@Autowired
	UserService userService;

	@Override
	public User getModel() {
		return user;
	}

	public String execute() {
		String enteredUsername=user.getUsername();
		String enteredPassword=user.getPassword();
		
		User authenticatedUser = userService.authenticate(enteredUsername, enteredPassword);
		System.out.println("User Found: "+ authenticatedUser);
		if(authenticatedUser!=null) {
			user=authenticatedUser;
			
			HttpSession session=ServletActionContext.getRequest().getSession();
			session.setAttribute("role", user.getRole());
			if("ADMIN".equals(user.getRole()))
				return "admin";
			else
				return "customer";
		}
		return ERROR;
	}

}