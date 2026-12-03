package com.example.storerating.config;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.*;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.crypto.password.PasswordEncoder;
@Configuration
public class DataInitializer {
 @Bean CommandLineRunner admin(JdbcTemplate db, PasswordEncoder encoder){ return args -> {
  Integer n=db.queryForObject("SELECT count(*) FROM app_users WHERE email=?",Integer.class,"admin@example.com");
  if(n==0) db.update("INSERT INTO app_users(name,email,password,address,role) VALUES(?,?,?,?,?)",
   "System Administrator","admin@example.com",encoder.encode("Admin@123"),"Administration","ADMIN");
 }; }
}
