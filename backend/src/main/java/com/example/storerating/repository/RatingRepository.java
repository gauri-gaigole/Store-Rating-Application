package com.example.storerating.repository;
import java.util.*;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
@Repository
public class RatingRepository {
 private final JdbcTemplate db;
 public RatingRepository(JdbcTemplate db){this.db=db;}
 public void upsert(long user,long store,int rating){
  db.update("INSERT INTO ratings(user_id,store_id,rating) VALUES(?,?,?) ON CONFLICT(user_id,store_id) DO UPDATE SET rating=EXCLUDED.rating,created_at=CURRENT_TIMESTAMP",user,store,rating);
 }
 public int count(){return db.queryForObject("SELECT count(*) FROM ratings",Integer.class);}
 public List<Map<String,Object>> ownerRatings(long owner){
  return db.queryForList("SELECT st.name store_name,u.name user_name,u.email,r.rating,r.created_at FROM ratings r JOIN stores st ON st.id=r.store_id JOIN app_users u ON u.id=r.user_id WHERE st.owner_id=? ORDER BY r.created_at DESC",owner);
 }
}
