package com.example.storerating.repository;
import java.util.*;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
@Repository
public class StoreRepository {
 private final JdbcTemplate db;
 public StoreRepository(JdbcTemplate db){this.db=db;}
 public long create(String n,String e,String a,Long owner){
  return db.queryForObject("INSERT INTO stores(name,email,address,owner_id) VALUES(?,?,?,?) RETURNING id",Long.class,n,e,a,owner);
 }
 public List<Map<String,Object>> list(String search,long userId){
  String q="%"+search.toLowerCase()+"%";
  return db.queryForList("SELECT s.id,s.name,s.email,s.address,COALESCE(ROUND(AVG(r.rating)::numeric,2),0) average_rating,(SELECT rating FROM ratings WHERE store_id=s.id AND user_id=?) my_rating FROM stores s LEFT JOIN ratings r ON r.store_id=s.id WHERE lower(s.name) LIKE ? OR lower(s.address) LIKE ? GROUP BY s.id ORDER BY s.name",userId,q,q);
 }
 public List<Map<String,Object>> ownerStores(long ownerId){
  return db.queryForList("SELECT s.id,s.name,COALESCE(ROUND(AVG(r.rating)::numeric,2),0) average_rating FROM stores s LEFT JOIN ratings r ON r.store_id=s.id WHERE owner_id=? GROUP BY s.id",ownerId);
 }
 public int count(){return db.queryForObject("SELECT count(*) FROM stores",Integer.class);}
}
