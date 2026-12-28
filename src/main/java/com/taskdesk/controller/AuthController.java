package com.taskdesk.controller;

import com.taskdesk.dto.LoginRequest;
import com.taskdesk.dto.RefreshTokenRequest;
import com.taskdesk.model.RefreshToken;
import com.taskdesk.repository.RefreshTokenRepository;
import com.taskdesk.security.JwtService;
import com.taskdesk.service.RefreshTokenService;
import com.taskdesk.service.TaskDeskUserDetails;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final RefreshTokenRepository refreshTokenRepository;
    private final RefreshTokenService refreshTokenService;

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

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public AuthController(AuthenticationManager authenticationManager, JwtService jwtService, RefreshTokenRepository refreshTokenRepository, RefreshTokenService refreshTokenService) {
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
        this.refreshTokenRepository = refreshTokenRepository;
        this.refreshTokenService = refreshTokenService;
    }

    @PostMapping("/login")
    public Map<String ,String> login(@RequestBody LoginRequest loginRequest){

        Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(
                loginRequest.username(),
                loginRequest.password()
        ));

        String accessToken = jwtService.generateToken(authentication.getName());

        RefreshToken refreshToken = refreshTokenService.createRefreshToken(authentication.getName());
        return Map.of(
                "AccessToken",accessToken,
                "RefreshToken",refreshToken.getToken()
        );
    }

    @PostMapping("/refresh")
    public Map<String ,String > refreshToken(@RequestBody RefreshTokenRequest request){

        RefreshToken newRefreshToken =
                refreshTokenService.rotateRefreshToken(request.refreshToken());
        String newAccessToken = jwtService.generateToken(newRefreshToken.getUsername());

        return Map.of("accessToken",newAccessToken,"RefreshToken",newRefreshToken.getToken());
    }
}
