package com.taskdesk.service;

import com.taskdesk.model.UserEntity;
import com.taskdesk.repository.UserRepository;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    public CustomUserDetailsService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }


    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        UserEntity user = userRepository.findByUsername(username).orElseThrow(()->new UsernameNotFoundException("user not found"+username));

        return new TaskDeskUserDetails(
                user.getId(),
                user.getUsername(),
                user.getPassword(),
                getAuthorities(user),
                user.isEnabled()
        );
    }

    private List<SimpleGrantedAuthority> getAuthorities(UserEntity user){

        List<SimpleGrantedAuthority> authorities = new ArrayList<>();

        if(user.getRole().equals("USER")){
            authorities.add(new SimpleGrantedAuthority("ROLE_USER"));
            authorities.add(new SimpleGrantedAuthority("TASK_CREATE"));
            authorities.add(new SimpleGrantedAuthority("TASK_READ"));
            authorities.add(new SimpleGrantedAuthority("TASK_UPDATE"));
        } else if (user.getRole().equals(("ADMIN"))) {
            authorities.add(new SimpleGrantedAuthority("ROLE_ADMIN"));
            authorities.add(new SimpleGrantedAuthority("TASK_CREATE"));
            authorities.add(new SimpleGrantedAuthority("TASK_READ"));
            authorities.add(new SimpleGrantedAuthority("TASK_UPDATE"));
            authorities.add(new SimpleGrantedAuthority("TASK_DELETE"));
        }
        return authorities;
    }
}
