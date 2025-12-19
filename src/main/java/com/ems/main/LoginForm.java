package com.ems.main;

import javax.servlet.http.HttpServletRequest;

import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.action.ActionMessage;

public class LoginForm extends ActionForm {
	private String username, password, role;

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}
	
	@Override
	public ActionErrors validate(ActionMapping mapping, HttpServletRequest request) {
		ActionErrors ae=new ActionErrors();
		if(username == null || username.isEmpty()) {
			ae.add("username", new ActionMessage("msg1"));
		}
		if(password == null || password.isEmpty()) {
			ae.add("username", new ActionMessage("msg2"));
		}
		if(role == null || role.isEmpty()) {
			ae.add("username", new ActionMessage("msg3"));
		}
		return ae;
	}
}
