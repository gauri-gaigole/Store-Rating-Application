package com.example.storerating.service;
import java.util.*;
import org.springframework.stereotype.Service;
import com.example.storerating.repository.*;
@Service
public class StoreService {
 private final StoreRepository stores; private final RatingRepository ratings;
 public StoreService(StoreRepository s,RatingRepository r){stores=s;ratings=r;}
 public List<Map<String,Object>> list(String q,long user){return stores.list(q,user);}
 public void rate(long user,long store,int rating){ratings.upsert(user,store,rating);}
 public void create(String n,String e,String a,Long owner){stores.create(n,e,a,owner);}
}
