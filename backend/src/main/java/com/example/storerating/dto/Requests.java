package com.example.storerating.dto;
import jakarta.validation.constraints.*;
public class Requests {
 public record Login(@Email @NotBlank String email,@NotBlank String password){}
 public record Register(@NotBlank @Size(min=20,max=60) String name,@Email @NotBlank String email,
  @NotBlank @Size(max=400) String address,@Pattern(regexp="^(?=.*[A-Z])(?=.*[^a-zA-Z0-9]).{8,16}$") String password){}
 public record NewUser(@NotBlank @Size(min=20,max=60) String name,@Email @NotBlank String email,
  @NotBlank @Size(max=400) String address,@Pattern(regexp="^(?=.*[A-Z])(?=.*[^a-zA-Z0-9]).{8,16}$") String password,
  @Pattern(regexp="ADMIN|USER|OWNER") String role){}
 public record NewStore(@NotBlank @Size(min=20,max=60) String name,@Email @NotBlank String email,
  @NotBlank @Size(max=400) String address,Long ownerId){}
 public record Rating(@Min(1) @Max(5) int rating){}
 public record PasswordChange(String currentPassword,@Pattern(regexp="^(?=.*[A-Z])(?=.*[^a-zA-Z0-9]).{8,16}$") String newPassword){}
}
