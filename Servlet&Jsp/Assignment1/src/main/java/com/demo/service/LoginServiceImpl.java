package com.demo.service;

import com.demo.beans.User;
import com.demo.dao.LoginDao;
import com.demo.dao.LoginDaoImpl;

public class LoginServiceImpl implements LoginService{
	
	private LoginDao ldao;
	public LoginServiceImpl() {
		super();
		
		ldao = new LoginDaoImpl();
	}
	
	
	@Override
	public User validateUser(String userName, String password) {
		
		return ldao.checkUser(userName , password);
	}

	@Override
	public boolean forgetPassword(String name, String em, String password) {
		
		
		
		return ldao.changePassword(name , em , password);
	}


	@Override
	public boolean newRegister(User myUser) {
	
		return ldao.addNewUser(myUser);
	}



	

	
}