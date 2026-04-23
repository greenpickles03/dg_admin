package com.dg.admin.service.imp;

import com.dg.admin.dto.CreateRequestDTO;
import com.dg.admin.dto.LoginRequestDTO;
import com.dg.admin.dto.ResponseDTO;

public interface UserServiceImp {

    ResponseDTO createAccount(CreateRequestDTO createRequestDTO);
    ResponseDTO loginAccount(LoginRequestDTO loginRequestDTO);
    ResponseDTO validateToken(String authHeader);

}
