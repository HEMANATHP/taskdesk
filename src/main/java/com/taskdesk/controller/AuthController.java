package com.taskdesk.controller;

import com.taskdesk.service.TaskDeskUserDetails;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @GetMapping("/me")
    public String getUsername(){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if(authentication !=null){
            TaskDeskUserDetails principal =(TaskDeskUserDetails) authentication.getPrincipal();
            System.out.println("User ID: " + principal.getId());
            System.out.println("Username: " + principal.getUsername());
        return authentication.getName();
        }
        return "nothing";
    }

    @GetMapping("/meAndThread")
    public Map<String,Object> getUserAndThread(){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if(authentication != null){
            return Map.of("user",authentication.getName(),
                    "Thread",Thread.currentThread().getName());
        }
        return null;
    }

    @GetMapping("/detailsofme")
    public Map<String,Object> getCurrentUserDetails(){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if(authentication !=null){
            return Map.of("username",authentication.getName(),
                    "Authentication",authentication.isAuthenticated(),
                    "Authorization",authentication.getAuthorities().stream().map(GrantedAuthority::getAuthority).toList());
        }
        return null;
    }
}
