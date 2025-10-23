package com.codegnan.service;

import java.util.List;

import com.codegnan.dto.Moblie;
import com.codegnan.exceptions.MoblieNotFoundException;

public interface MoblieService {
	void save(Moblie moblie) throws MoblieNotFoundException;

	List<Moblie> getAllMoblies();

	Moblie getMoblie(int id) throws MoblieNotFoundException;

	Moblie updateMoblie(Moblie moblie) throws MoblieNotFoundException;

	void deleteMoblie(int id) throws MoblieNotFoundException;
	
	void sellMoblie(String str ,int count) throws MoblieNotFoundException;
	
	void salesOfMoblies(String name, int count) throws MoblieNotFoundException;
	
	void deleteAllMobiles();
}
