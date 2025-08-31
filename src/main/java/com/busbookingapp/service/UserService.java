package com.busbookingapp.service;

import com.busbookingapp.payload.UserDTO;
import org.springframework.core.io.InputStreamResource;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface UserService {

    public UserDTO createUser(UserDTO userDTO);
    Page<UserDTO> getUsers(Pageable pageable);

     public  void deleteById(long userId);

     UserDTO updateUser(long userId,UserDTO userDTO);

    InputStreamResource getUserAsExcel();
    InputStreamResource getUserAsPdf() throws Exception;
    InputStreamResource getUserCsv();
}
