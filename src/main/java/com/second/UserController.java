package com.second;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.second.entity.User;
import com.second.userservice.UserService;

@RestController
public class UserController
{
	@Autowired
	private UserService service;
	
	@PostMapping("/user")
   public ResponseEntity<User> createuser(@RequestBody User user)
   {
	 User user1 = service.saveuser(user);
	 return ResponseEntity.status(HttpStatus.CREATED).body(user1);   
   }
	@GetMapping("/user")
	public ResponseEntity<List<User>>getalluser()
	{
		List<User>user2 = service.getalluser();
		System.out.println(user2);
		return ResponseEntity.ok(user2);
	}
	@GetMapping("/user/{userid}")
	public ResponseEntity<User>getsingleuser(@PathVariable int userid)
	{
		User user3 = service.getsingleuser(userid);
		System.out.println(user3);
				return ResponseEntity.ok(user3);
	}
	@PutMapping("/user/{userid}")
	public ResponseEntity<User> updat(@RequestBody User user ,@PathVariable int userid)
	{
		user.setUid(userid);
		User updateduser = service.updateuser(userid);
		System.out.println(updateduser);
		return ResponseEntity.ok(updateduser);
    }
	@DeleteMapping("/user/{userid}")
	public ResponseEntity<String> deleteduser(@PathVariable int userid)
	{
		service.deleteuser(userid);
		return ResponseEntity.ok("user deleted successfully");
	}
	@PostMapping("/users")
	public ResponseEntity<List<User>>multiuser(@RequestBody List<User> user)
	{
		List<User>listofuser = service.savealluser(user);
		System.out.println(listofuser);
		return ResponseEntity.ok(listofuser);
		
	}

}
