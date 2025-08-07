package com.example.Student.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.example.Student.DTO.UserDTO;
import com.example.Student.Entity.User;
import com.example.Student.Repository.UserRepository;
import com.example.Student.Util.JwtUtil;

import java.util.Arrays;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JwtUtil jwtutil;

    public User addUser(User user) {
        return userRepository.save(user);
    }

    public User getUserById(int id) {
        return userRepository.findById(id).orElse(null);
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public UserDTO login(String name, String password) {
        Optional<User> users = userRepository.findByUserNameAndPassword(name, password);
        if (users.isPresent()) {
            User user = users.get();
            UserDTO dto = new UserDTO();
            dto.setUserName(user.getUserName());
            dto.setPassword(user.getPassword());
            return dto;
        }
        return null;
    }

    public ResponseEntity<?> validateToken(String token) {
        try {
            token = token.replace("Bearer ", "");

            if (!jwtutil.isTokenExpired(token)) {
                String username = jwtutil.extractUsername(token);
                return ResponseEntity.ok("Token valid for user: " + username);
            } else {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Token expired");
            }

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid token: " + e.getMessage());
                    }
    }

    public User updateUser(int id, User updatedUser) {
        User existing = userRepository.findById(id).orElse(null);
        if (existing != null) {
            existing.setUserName(updatedUser.getUserName());
            existing.setPassword(updatedUser.getPassword());
            existing.setStudentId(updatedUser.getStudentId());
            return userRepository.save(existing); 
        }
        return null;
    }

    public void deleteUser(int id) {
        userRepository.deleteById(id);
    }

    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		Optional<User> userOptional = userRepository.findByUserName(username);
		if (!userOptional.isPresent()) {
			throw new UsernameNotFoundException("Invalid username or password.");
		}
		User user = userOptional.get();
		return new org.springframework.security.core.userdetails.User(user.getUserName(), user.getPassword(),
				getAuthority());
	}

    private List<SimpleGrantedAuthority> getAuthority() {
        return Arrays.asList(new SimpleGrantedAuthority("ROLE_ADMIN"));
    }

}
