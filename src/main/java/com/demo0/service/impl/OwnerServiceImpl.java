package com.demo0.service.impl;

import java.util.List;
import java.util.Optional;

import com.demo0.dto.OwnerDTO;
import com.demo0.exception.DuplicateOwnerException;
import com.demo0.exception.OwnerNotFoundException;
import com.demo0.repository.OwnerRepository;
import com.demo0.repository.impl.OwnerRepositoryImpl;
import com.demo0.service.OwnerService;

public class OwnerServiceImpl  implements OwnerService{
	
	private OwnerRepository ownerRepository;
	private static final String OWNER_ALREADY_EXISTS = "Owner already exists with ownerId ";
	private static final String OWNER_NOT_FOUND = "Can't find owner with ownerId ";

	public OwnerServiceImpl() {
		this.ownerRepository = new OwnerRepositoryImpl();
	}

	@Override
	public void saveOwner(OwnerDTO ownerDTO) throws DuplicateOwnerException {
		Optional<OwnerDTO> existingOwnerDTO = ownerRepository.findOwner(ownerDTO.getId());
		if (existingOwnerDTO.isPresent()) {
			throw new DuplicateOwnerException(OWNER_ALREADY_EXISTS + ownerDTO.getId());
		} else {
			ownerRepository.saveOwner(ownerDTO);
		}
	}

	@Override
	public OwnerDTO findOwner(int ownerId) throws OwnerNotFoundException {
		Optional<OwnerDTO> ownerDTO = ownerRepository.findOwner(ownerId);
		if (ownerDTO.isEmpty()) {
			throw new OwnerNotFoundException(OWNER_NOT_FOUND + ownerId);
		} else {
			return ownerDTO.get();
		}
	}

	@Override
	public void updatePetDetails(int ownerId, String petName) throws OwnerNotFoundException {
		Optional<OwnerDTO> ownerDTO = ownerRepository.findOwner(ownerId);
		if (ownerDTO.isEmpty()) {
			throw new OwnerNotFoundException(OWNER_NOT_FOUND + ownerId);
		} else {
			ownerRepository.updatePetDetails(ownerId, petName);
		}
	}

	@Override
	public void deleteOwner(int ownerId) throws OwnerNotFoundException {
		Optional<OwnerDTO> ownerDTO = ownerRepository.findOwner(ownerId);
		if (ownerDTO.isEmpty()) {
			throw new OwnerNotFoundException(OWNER_NOT_FOUND + ownerId);
		} else {
			ownerRepository.deleteOwner(ownerId);
		}
	}

	@Override
	public List<OwnerDTO> findAllOwners() {
		return ownerRepository.findAllOwners();
	}


}
