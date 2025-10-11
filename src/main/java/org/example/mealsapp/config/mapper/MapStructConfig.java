package org.example.mealsapp.config.mapper;

import org.mapstruct.ReportingPolicy;


@org.mapstruct.MapperConfig(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.IGNORE
)
public interface MapStructConfig {

}
