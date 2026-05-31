package com.doctorappointment.admin.service;

import com.doctorappointment.admin.dto.UserDTO;
import com.doctorappointment.admin.model.User;
import com.doctorappointment.admin.model.UserRole;
import java.util.List;
import java.util.Optional;

public interface UserService {
    List<UserDTO> getAllUsers();
    Optional<UserDTO> getUserById(Long id);
    UserDTO createUser(UserDTO userDTO);
    UserDTO updateUser(Long id, UserDTO userDTO);
    void deleteUser(Long id);
    List<UserDTO> getUsersByRole(UserRole role);
    Optional<UserDTO> getUserByUsername(String username);
    Optional<UserDTO> getUserByEmail(String email);
}