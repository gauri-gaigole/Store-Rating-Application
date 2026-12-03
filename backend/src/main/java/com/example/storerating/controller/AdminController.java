package com.example.storerating.controller;
import java.util.*;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import com.example.storerating.dto.Requests;
import com.example.storerating.service.*;
@RestController @RequestMapping("/api/admin")
public class AdminController {
 private final AdminService admin;private final AuthService auth;private final StoreService stores;
 public AdminController(AdminService a,AuthService u,StoreService s){admin=a;auth=u;stores=s;}
 @GetMapping("/dashboard") public Map<String,Integer> dashboard(HttpSession s){check(s);return admin.dashboard();}
 @GetMapping("/users") public List<Map<String,Object>> users(@RequestParam(defaultValue="") String search,HttpSession s){check(s);return admin.users(search);}
 @PostMapping("/users") public Map<String,String> addUser(@Valid @RequestBody Requests.NewUser r,HttpSession s){
  check(s);auth.register(r.name(),r.email(),r.password(),r.address(),r.role());return Map.of("message","User created");
 }
 @PostMapping("/stores") public Map<String,String> addStore(@Valid @RequestBody Requests.NewStore r,HttpSession s){
  check(s);stores.create(r.name(),r.email(),r.address(),r.ownerId());return Map.of("message","Store created");
 }
 private void check(HttpSession s){if(!"ADMIN".equals(s.getAttribute("role")))throw new IllegalArgumentException("Admin access required");}
}
