package com.example.storerating.repository;
import java.util.*;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
@Repository
public class UserRepository {
 private final JdbcTemplate db;
 public UserRepository(JdbcTemplate db){this.db=db;}
 public Map<String,Object> byEmail(String email){
  List<Map<String,Object>> rows=db.queryForList("SELECT * FROM app_users WHERE lower(email)=lower(?)",email);
  return rows.isEmpty()?null:rows.get(0);
 }
 public Map<String,Object> byId(long id){
  List<Map<String,Object>> rows=db.queryForList("SELECT id,name,email,address,role FROM app_users WHERE id=?",id);
  return rows.isEmpty()?null:rows.get(0);
 }
 public long create(String n,String e,String p,String a,String r){
  return db.queryForObject("INSERT INTO app_users(name,email,password,address,role) VALUES(?,?,?,?,?) RETURNING id",Long.class,n,e,p,a,r);
 }
 public void changePassword(long id,String p){db.update("UPDATE app_users SET password=? WHERE id=?",p,id);}
 public List<Map<String,Object>> search(String s){
  String q="%"+s.toLowerCase()+"%";
  return db.queryForList("SELECT id,name,email,address,role FROM app_users WHERE lower(name) LIKE ? OR lower(email) LIKE ? OR lower(address) LIKE ? ORDER BY name",q,q,q);
 }
 public int count(){return db.queryForObject("SELECT count(*) FROM app_users",Integer.class);}
}
