package com.training.action;

import com.opensymphony.xwork2.ActionContext;
import com.opensymphony.xwork2.ActionSupport;
import com.training.model.User;

public class CustomerDashboardAction extends ActionSupport {

    public String execute() {

        // get user from stack (from previous action)
        User user = (User) ActionContext.getContext()
                        .getValueStack()
                        .findValue("user");

        // push user again to top
//        ActionContext.getContext().getValueStack().push(user);

        return SUCCESS;
    }
}