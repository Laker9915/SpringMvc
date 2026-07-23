package ru.laker.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;
import ru.laker.entity.Department;
import ru.laker.entity.dto.DepartmentDto;

import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, unmappedSourcePolicy = ReportingPolicy.IGNORE)
public interface DepartmentMapper {

    Department toEntity(DepartmentDto departmentDto);

    DepartmentDto toDto(Department department);

    List<DepartmentDto> toListDepartmentDto(List<Department> departmentList);

    @Mapping(target = "id", ignore = true)
    void partialUpdate(@MappingTarget Department entityToUpdate, DepartmentDto dtoSource);
}
