package org.example.repo;


import org.example.domain.ClientView;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ClientViewRepository extends CrudRepository<ClientView,String> {
}
