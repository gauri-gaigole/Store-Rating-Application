package com.example.storerating.service;
import java.util.*;
import org.springframework.stereotype.Service;
import com.example.storerating.repository.*;
@Service
public class AdminService {
 private final UserRepository users;private final StoreRepository stores;private final RatingRepository ratings;
 public AdminService(UserRepository u,StoreRepository s,RatingRepository r){users=u;stores=s;ratings=r;}
 public Map<String,Integer> dashboard(){return Map.of("users",users.count(),"stores",stores.count(),"ratings",ratings.count());}
 public List<Map<String,Object>> users(String q){return users.search(q);}
}
