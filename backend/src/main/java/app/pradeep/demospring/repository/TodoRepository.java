package app.pradeep.demospring.repository;


import app.pradeep.demospring.entities.Todo;
import org.springframework.data.repository.CrudRepository;

public interface TodoRepository extends CrudRepository<Todo, Long> {

}
