package com.flyway.configuration.mapper;

import org.mapstruct.Mapper;

import com.flyway.dto.UI.PersonelDtoUI;
import com.flyway.dto.dtos.PersonelDto;
import com.flyway.models.Personel;

@Mapper(componentModel = "spring")
public interface PersonelMapper extends BaseMapper<Personel, PersonelDto, PersonelDtoUI> {

}
