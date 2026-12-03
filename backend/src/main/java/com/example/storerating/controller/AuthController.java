package com.example.storerating.controller;
import java.util.*;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import com.example.storerating.dto.Requests;
import com.example.storerating.service.AuthService;
@RestController @RequestMapping("/api/auth")
public class AuthController {
 private final AuthService auth;
 public AuthController(AuthService a){auth=a;}
 @PostMapping("/login") public Map<String,Object> login(@Valid @RequestBody Requests.Login r,HttpSession s){
  Map<String,Object> u=auth.login(r.email(),r.password());s.setAttribute("userId",((Number)u.get("id")).longValue());s.setAttribute("role",u.get("role"));return u;
 }
 @PostMapping("/register") public Map<String,String> register(@Valid @RequestBody Requests.Register r){
  auth.register(r.name(),r.email(),r.password(),r.address(),"USER");return Map.of("message","Registration successful");
 }
 @GetMapping("/me") public Map<String,Object> me(HttpSession s){
  if(s.getAttribute("userId")==null)throw new IllegalArgumentException("Not logged in");
  return Map.of("id",s.getAttribute("userId"),"role",s.getAttribute("role"));
 }
 @PostMapping("/logout") public Map<String,String> logout(HttpSession s){s.invalidate();return Map.of("message","Logged out");}
 @PostMapping("/password") public Map<String,String> password(@RequestBody Requests.PasswordChange r,HttpSession s){
  Long id=(Long)s.getAttribute("userId");if(id==null)throw new IllegalArgumentException("Not logged in");
  if(!auth.passwordMatches(id,r.currentPassword()))throw new IllegalArgumentException("Current password is incorrect");
  auth.updatePassword(id,r.newPassword());return Map.of("message","Password updated");
 }
}
