package com.demo0.service;

import java.util.List;

import com.demo0.dto.OwnerDTO;
import com.demo0.exception.DuplicateOwnerException;
import com.demo0.exception.OwnerNotFoundException;

public interface OwnerService {

	void saveOwner(OwnerDTO ownerDTO) throws DuplicateOwnerException;
	
	OwnerDTO findOwner(int ownerId) throws OwnerNotFoundException;
	
	void updatePetDetails(int ownerId, String petName) throws OwnerNotFoundException;
	
	void deleteOwner(int ownerId) throws OwnerNotFoundException;
	
	List<OwnerDTO> findAllOwners();
	
	
}
