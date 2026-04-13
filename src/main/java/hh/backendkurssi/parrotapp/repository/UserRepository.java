package hh.backendkurssi.parrotapp.repository;

import org.springframework.data.repository.CrudRepository;
import hh.backendkurssi.parrotapp.domain.AppUser;

public interface UserRepository extends CrudRepository<AppUser, Long> {

    AppUser findByUsername(String username);
    
}