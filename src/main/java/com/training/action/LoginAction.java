package com.training.action;

import javax.servlet.http.HttpSession;

import org.apache.struts2.ServletActionContext;
import org.springframework.beans.factory.annotation.Autowired;

import com.opensymphony.xwork2.ActionSupport;
import com.training.model.User;
import com.training.service.UserService;

import lombok.Data;

@Data
public class LoginAction extends ActionSupport {

    private String username;
    private String password;

    @Autowired
    private UserService userService;

    @Override
    public String execute() {

        User user = userService.authenticate(username, password);
        
        System.out.println("Entered Username: " + username);
        System.out.println("Entered Password: " + password);
        System.out.println("User Found: " + user);
        
        
        if (user != null) {
        	
            HttpSession session = ServletActionContext.getRequest().getSession();

            session.setAttribute("role", user.getRole());
            System.out.println("Logged Role: " + user.getRole());
          
            if ("ADMIN".equals(user.getRole()))
                return "admin";
            else
                return "customer";
        }
        return ERROR;
    }

  
}