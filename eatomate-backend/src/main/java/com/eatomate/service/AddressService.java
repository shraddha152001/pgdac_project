package com.eatomate.service;

import java.util.List;

import com.eatomate.entity.Address;
import com.eatomate.entity.User;

public interface AddressService {
	
	Address addAddress(Address address);
	
	Address updateAddress(Address address);
	
	Address getAddressById(int addressId);

}
