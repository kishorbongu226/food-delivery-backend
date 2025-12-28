package in.kishorbongu.foodiesapi.service;

import in.kishorbongu.foodiesapi.io.UserRequest;
import in.kishorbongu.foodiesapi.io.UserResponse;

public interface UserService {

    UserResponse registerUser(UserRequest request);

    String findByUserId();
}
