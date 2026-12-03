package com.luminar.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.luminar.entity.Admin;
import com.luminar.repository.AdminRepository;

@Service
public class AdminServiceImpl implements AdminService {
	private AdminRepository adminRepository;
	
	@Autowired
	public void setLoginRepository(AdminRepository repo) {
		this.adminRepository = repo;
	}
	
	@Override
	public boolean adminLogin(Admin admin) {
		
		 return adminRepository
					.findByLoginEmailAndLoginPassword(admin.getLoginEmail(), admin.getLoginPassword())
		            .isPresent();
	}

}
