package com.example.storerating.service;
import java.util.*;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;
@Component
public class PasswordLookup {
 private static JdbcTemplate jdbc;
 public PasswordLookup(JdbcTemplate db){jdbc=db;}
 static List<Map<String,Object>> find(Object ignored,long id){return jdbc.queryForList("SELECT password FROM app_users WHERE id=?",id);}
}
