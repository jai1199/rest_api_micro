package com.second.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.second.entity.User;
import com.second.repository.UserRepository;
import com.second.userservice.UserService;

@Service
public class UserServiceImpl implements UserService
{
	@Autowired
	private UserRepository repository;

	@Override
	public User saveuser(User user) 
	{
	  User user1 = repository.save(user);
		return user1;
	}

	@Override
	public List<User> getalluser() {
		
		 List<User> user2 = repository.findAll();
		 return user2;
	}

	@Override
	public User getsingleuser(int userid) {
	
		return repository.findById(userid).orElseThrow(()-> new RuntimeException("user not found with this id" +userid));

	}
	@Override
	public User updateuser(int userid) {
		
		return repository.save(userid);
	}

	@Override
	public void deleteuser(int userid) {
		
		repository.deleteById(userid);
	}

	@Override
	public List<User> savealluser(List<User> user) {
		//List<User>list = repository.saveAll(user);
		//return list;
		return repository.saveAll(user);
	}

}
