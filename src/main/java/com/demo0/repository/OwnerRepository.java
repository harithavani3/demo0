package com.demo0.repository;

import java.util.List;
import java.util.Optional;

import com.demo0.dto.OwnerDTO;

public interface OwnerRepository {

	void saveOwner(OwnerDTO owner);
	
	Optional<OwnerDTO> findOwner(int ownerId);
	
	void updatePetDetails(int ownerId, String petName);
	
	void deleteOwner(int ownerId);
	
	List<OwnerDTO> findAllOwners();
	
}
