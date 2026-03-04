package com.training.interceptor;

import java.util.Map;

import com.opensymphony.xwork2.ActionInvocation;
import com.opensymphony.xwork2.interceptor.AbstractInterceptor;
import com.opensymphony.xwork2.ActionContext;

public class RoleInterceptor extends AbstractInterceptor {

    private String requiredRole;

    public void setRequiredRole(String requiredRole) {
        this.requiredRole = requiredRole;
    }

    @Override
    public String intercept(ActionInvocation invocation) throws Exception {

        Map<String, Object> session = ActionContext.getContext().getSession();

        if (session == null) {
            return "unauthorized";
        }

        String role = (String) session.get("role");

        System.out.println("Session Role: " + role);
        System.out.println("Required Role: " + requiredRole);

        if (role == null || !role.equalsIgnoreCase(requiredRole)) {
            return "unauthorized";
        }

        return invocation.invoke();
    }
}