package com.ems.main;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.Action;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.action.ActionMessage;
import org.apache.struts.action.ActionMessages;

public class LoginAction extends Action {

	@Override
	public ActionForward execute(ActionMapping mapping, ActionForm form, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		LoginForm lf = (LoginForm)form;
		ActionForward af = mapping.findForward("success");
		
		//check if login is valid from database
		if(!(lf.getUsername().isEmpty() || lf.getPassword().isEmpty() || lf.getRole().isEmpty())) {			
			if(lf.getRole().equals("admin")) {
				af = mapping.findForward("adminsuccess");
			} else if(lf.getRole().equals("employee")) {
				af = mapping.findForward("employeesuccess");
			} else if(lf.getRole().equals("user")) {
				af = mapping.findForward("usersuccess");
			}	
		} else {
			ActionMessages am = new ActionMessages();
			am.add("username", new ActionMessage("msg4"));
			am.add("password", new ActionMessage("msg5"));
			addErrors(request, am);
			af = mapping.findForward("samepage");
		}
		return af;
	}
}
