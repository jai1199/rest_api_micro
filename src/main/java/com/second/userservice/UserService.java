package com.second.userservice;

import java.util.List;

import com.second.entity.User;

public interface UserService 
{
  public  User saveuser(User user);
  public  List<User> getalluser();
  public  User getsingleuser(int userid);
  public  User updateuser(int userid);
  public  void deleteuser(int userid);
  public List<User>savealluser(List<User> user);
}
