package com.example.storerating.controller;
import java.util.*;
import jakarta.servlet.http.HttpSession;
import org.springframework.web.bind.annotation.*;
import com.example.storerating.service.OwnerService;
@RestController @RequestMapping("/api/owner")
public class OwnerController {
 private final OwnerService owner;
 public OwnerController(OwnerService o){owner=o;}
 @GetMapping("/dashboard") public Map<String,Object> dashboard(HttpSession s){
  if(!"OWNER".equals(s.getAttribute("role")))throw new IllegalArgumentException("Owner access required");
  return owner.dashboard(((Number)s.getAttribute("userId")).longValue());
 }
}
