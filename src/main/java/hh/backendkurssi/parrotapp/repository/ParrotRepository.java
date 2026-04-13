package hh.backendkurssi.parrotapp.repository;

import java.util.List;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import hh.backendkurssi.parrotapp.domain.Parrot;

@RepositoryRestResource(path = "parrots")
public interface ParrotRepository extends CrudRepository<Parrot, Long> {

    List<Parrot> findByNameContainingIgnoreCase(@Param("name") String name);
}
