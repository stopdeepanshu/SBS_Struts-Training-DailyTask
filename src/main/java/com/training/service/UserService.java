package com.training.service;

import com.training.model.User;

public interface UserService {
	User authenticate(String username, String password);
}
