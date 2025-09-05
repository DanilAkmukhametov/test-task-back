package test.task.testTask.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import test.task.testTask.Entity.Categories;

import java.util.List;

public interface CategoriesRepository extends JpaRepository<Categories, Integer> {

    @Query(nativeQuery = true, value = "select * from Categories where name = ?1")
     public List<Categories> findByName(String name);
}
