package com.second.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class User 
{
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
 private int uid;
 private String name;
 private String email;
 private String about;
 
public User(int uid, String name, String email, String about) {
	super();
	this.uid = uid;
	this.name = name;
	this.email = email;
	this.about = about;
}

public User() {
	super();
}
public int getUid() {
	return uid;
}
public void setUid(int uid) {
	this.uid = uid;
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public String getEmail() {
	return email;
}
public void setEmail(String email) {
	this.email = email;
}
public String getAbout() {
	return about;
}
public void setAbout(String about) {
	this.about = about;
}
@Override
public String toString() {
	return "User [uid=" + uid + ", name=" + name + ", email=" + email + ", about=" + about + "]";
}
 
}
