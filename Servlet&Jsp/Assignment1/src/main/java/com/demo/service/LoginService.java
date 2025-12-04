package com.demo.service;

import com.demo.beans.User;

public interface LoginService {

	User validateUser(String userName, String password);

	boolean forgetPassword(String name,String em, String password);

	boolean newRegister(User myUser);

}