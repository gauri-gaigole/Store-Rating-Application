package com.example.storerating.service;
import java.util.*;
import org.springframework.stereotype.Service;
import com.example.storerating.repository.*;
@Service
public class OwnerService {
 private final StoreRepository stores;private final RatingRepository ratings;
 public OwnerService(StoreRepository s,RatingRepository r){stores=s;ratings=r;}
 public Map<String,Object> dashboard(long id){return Map.of("stores",stores.ownerStores(id),"ratings",ratings.ownerRatings(id));}
}
