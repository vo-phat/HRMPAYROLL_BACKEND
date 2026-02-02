package HRMPayroll_Backend.service.interfaces;

import HRMPayroll_Backend.dto.authentication.request.LoginRequest;
import HRMPayroll_Backend.dto.authentication.request.RegisterRequest;
import HRMPayroll_Backend.dto.authentication.response.LoginResponse;
import HRMPayroll_Backend.dto.authentication.response.RegisterResponse;

public interface IAuthentication {
    RegisterResponse register (RegisterRequest registerRequest);

    LoginResponse login (LoginRequest loginRequest);

    String generateToken (String userName);
}
