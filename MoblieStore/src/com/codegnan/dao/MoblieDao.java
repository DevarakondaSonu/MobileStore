package com.codegnan.dao;

import java.util.List;

import com.codegnan.dto.Moblie;
import com.codegnan.exceptions.MoblieNotFoundException;

public interface MoblieDao {

	void add(Moblie moblie) throws MoblieNotFoundException;

	List<Moblie> getAllMoblies();

	Moblie findById(int id) throws MoblieNotFoundException;

	Moblie updateById(Moblie moblie) throws MoblieNotFoundException;

	void deleteById(int id) throws MoblieNotFoundException;
	
	void sellByName(String str , int count) throws MoblieNotFoundException;
	
	int salesByStock(String name,int count) throws MoblieNotFoundException;
	
	void deleteAll();
}