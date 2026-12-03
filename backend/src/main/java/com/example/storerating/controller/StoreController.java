package com.example.storerating.controller;
import java.util.*;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import com.example.storerating.dto.Requests;
import com.example.storerating.service.StoreService;
@RestController @RequestMapping("/api/stores")
public class StoreController {
 private final StoreService stores;
 public StoreController(StoreService s){stores=s;}
 @GetMapping public List<Map<String,Object>> list(@RequestParam(defaultValue="") String search,HttpSession s){
  return stores.list(search,userId(s));
 }
 @PostMapping("/{id}/rating") public Map<String,String> rate(@PathVariable long id,@Valid @RequestBody Requests.Rating r,HttpSession s){
  stores.rate(userId(s),id,r.rating());return Map.of("message","Rating saved");
 }
 private long userId(HttpSession s){Object id=s.getAttribute("userId");if(id==null)throw new IllegalArgumentException("Not logged in");return ((Number)id).longValue();}
}
