package org.andtec.beneficios.mapper;


import org.andtec.beneficios.dtos.BeneficioRequest;
import org.andtec.beneficios.dtos.BeneficioResponse;
import org.andtec.beneficios.infraEstructure.entity.Beneficio;
import org.mapstruct.Mapper;

import java.util.List;
@Mapper(componentModel = "Spring")
public interface BeneficioMapper {
    Beneficio toEntity(BeneficioRequest beneficioRequest);
    BeneficioResponse toDto(Beneficio beneficio);

    List<Beneficio> toEntityList(List<BeneficioRequest> beneficioRequests);
    List<BeneficioResponse> toDtoList(List<Beneficio> beneficios);

}
