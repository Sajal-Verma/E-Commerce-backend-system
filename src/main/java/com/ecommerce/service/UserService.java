package com.ecommerce.service;

import com.ecommerce.entity.User;

public interface UserService {

    User getUserByEmail(String email);

    User saveUser(User user);
}
