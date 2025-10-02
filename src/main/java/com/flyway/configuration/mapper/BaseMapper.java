package com.flyway.configuration.mapper;

import java.util.List;

public interface BaseMapper<E,D,U> {
	
	E toEntityFromDto(D dto);
	
	D toDtoFromEntity(E entity);
	
	D toDtoFromDtoUI(U dtoUI);
	
	E toEntityFromDtoUI(U dtoUI);
	
	List<D> toDtoListFromEntityList(List<E> entities);
	
	
}
