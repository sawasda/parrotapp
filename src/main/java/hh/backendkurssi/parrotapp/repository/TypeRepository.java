package hh.backendkurssi.parrotapp.repository;

import org.springframework.data.repository.CrudRepository;
import java.util.List;
import hh.backendkurssi.parrotapp.domain.ParrotType;

public interface TypeRepository extends CrudRepository<ParrotType, Long> {

    List<ParrotType> findByTypeName(String typeName);

}
