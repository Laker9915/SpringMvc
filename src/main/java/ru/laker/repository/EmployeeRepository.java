package ru.laker.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.laker.entity.Employee;
import ru.laker.entity.projection.EmployeeProjection;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    @EntityGraph(attributePaths = {"department"}, type = EntityGraph.EntityGraphType.FETCH)
    Page<EmployeeProjection> findAllBy(Pageable pageable);


    @EntityGraph(attributePaths = {"department"}, type = EntityGraph.EntityGraphType.FETCH)
    EmployeeProjection findProjectionById(Long id);
}
