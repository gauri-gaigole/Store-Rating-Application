package com.example.storerating.service;
import java.util.*;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.password.PasswordEncoder;
import com.example.storerating.repository.UserRepository;
@Service
public class AuthService {
 private final UserRepository users; private final PasswordEncoder encoder;
 public AuthService(UserRepository u,PasswordEncoder e){users=u;encoder=e;}
 public Map<String,Object> login(String email,String password){
  Map<String,Object> u=users.byEmail(email);
  if(u==null||!encoder.matches(password,(String)u.get("password"))) throw new IllegalArgumentException("Invalid email or password");
  u.remove("password"); return u;
 }
 public void register(String n,String e,String p,String a,String role){
  if(users.byEmail(e)!=null) throw new IllegalArgumentException("Email already exists");
  users.create(n,e,encoder.encode(p),a,role);
 }
 public boolean passwordMatches(long id,String p){
  List<Map<String,Object>> rows=usersPassword(id);
  return !rows.isEmpty()&&encoder.matches(p,(String)rows.get(0).get("password"));
 }
 private List<Map<String,Object>> usersPassword(long id){
  // Password is fetched only for current-password verification.
  return passwordQuery(id);
 }
 private List<Map<String,Object>> passwordQuery(long id){return PasswordLookup.find(users,id);}
 public void updatePassword(long id,String p){users.changePassword(id,encoder.encode(p));}
}
