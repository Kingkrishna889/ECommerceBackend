package com.krishEcom.service;

import com.krishEcom.exception.UserException;
import com.krishEcom.model.User;

public interface UserService {

	public User findUserProfileByJwt(String jwt) throws UserException;
	
	public User findUserByEmail(String email) throws UserException;


}
