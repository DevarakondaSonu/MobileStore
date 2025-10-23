package com.codegnan.controller;

import java.util.List;

import com.codegnan.dto.Moblie;
import com.codegnan.exceptions.MoblieNotFoundException;
import com.codegnan.service.MoblieService;
import com.codegnan.service.MoblieServiceImp;

public class MoblieStoreManagement {
	public static void main(String[] args)  throws MoblieNotFoundException{
		MoblieService moblieService = new MoblieServiceImp();
		
		moblieService.save(new Moblie(1001, "Samsung Galaxy S23", 74999.00, 15));
		moblieService.save(new Moblie(1002, "Apple iPhone 15", 89999.00, 10));
		moblieService.save(new Moblie(1003, "OnePlus 12R", 45999.00, 20));
		moblieService.save(new Moblie(1004, "Xiaomi Redmi Note 13 Pro", 23999.00, 25));
		moblieService.save(new Moblie(1005, "Realme 12 Pro+", 29999.00, 18));
		moblieService.save(new Moblie(1006, "Google Pixel 8", 69999.00, 12));
		moblieService.save(new Moblie(1007, "Vivo V30", 34999.00, 22));
		moblieService.save(new Moblie(1008, "Oppo Reno 11", 38999.00, 16));
		moblieService.save(new Moblie(1009, "Motorola Edge 50", 32999.00, 14));
		moblieService.save(new Moblie(1010, "Nothing Phone 2", 42999.00, 9));
		
		System.out.println("All Mobile Phones List : ");
		List<Moblie> list = moblieService.getAllMoblies();
		list.stream().forEach(System.out::println);
		
		System.out.print("Get Mobile by ID : ");
		System.out.println(moblieService.getMoblie(1002));
		
		System.out.println(moblieService.updateMoblie(new Moblie(1001,"Samsung Galaxy S23",74999.00,20)));
		
		moblieService.deleteMoblie(1002);
		
		System.out.print("delete all mobiles from store : ");
		moblieService.deleteAllMobiles();
	}
}