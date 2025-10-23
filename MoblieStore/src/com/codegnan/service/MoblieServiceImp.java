package com.codegnan.service;

import java.util.List;

import com.codegnan.dao.MoblieDaoImp;
import com.codegnan.dto.Moblie;
import com.codegnan.exceptions.MoblieNotFoundException;

public class MoblieServiceImp implements MoblieService{
	
	MoblieDaoImp md = new MoblieDaoImp();

	@Override
	public void save(Moblie moblie) throws MoblieNotFoundException {
		md.add(moblie);
	}

	@Override
	public List<Moblie> getAllMoblies() {
		return md.getAllMoblies();
	}

	@Override
	public Moblie getMoblie(int id) throws MoblieNotFoundException {
		return md.findById(id);
	}

	@Override
	public Moblie updateMoblie(Moblie moblie) throws MoblieNotFoundException {
		return md.updateById(moblie);
	}

	@Override
	public void deleteMoblie(int id) throws MoblieNotFoundException {
		md.deleteById(id);
	}

	@Override
	public void sellMoblie(String str , int count) throws MoblieNotFoundException {
		md.sellByName(str ,count);
	}

	@Override
	public void salesOfMoblies(String name, int count) throws MoblieNotFoundException{
		md.salesByStock(name, count);
	}

	@Override
	public void deleteAllMobiles() {
		md.deleteAll();
	}

}
