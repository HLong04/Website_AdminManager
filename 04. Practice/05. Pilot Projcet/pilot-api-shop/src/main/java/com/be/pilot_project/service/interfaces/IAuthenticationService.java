package com.be.pilot_project.service.interfaces;

import com.be.pilot_project.dto.AuthenticationDTO;
import com.be.pilot_project.utils.FormChangePassword;

public interface IAuthenticationService {
	AuthenticationDTO AuthorizeCustomer(String username, String password);
	
	boolean ChangePassword(Integer id, FormChangePassword form);
}
