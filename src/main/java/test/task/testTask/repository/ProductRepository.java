package test.task.testTask.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import test.task.testTask.Entity.Product;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Integer> {


    @Query(nativeQuery = true, value = "select * from Product where category = ?1")
    List<Product> findProductsByNameCategory(String name);

    @Query(nativeQuery = true, value = "select * from Product where name like %?1%")
    List<Product> findProductsByName(String name);

    @Query(nativeQuery = true, value = "select * from Product where name = ?1")
    List<Product> findProductsByStrictName(String name);

    @Query(nativeQuery = true, value = "select * from Product where price >= ?1 and price <= ?2")
    List<Product> findProductsByPrice(String startPrice, String endPrice);

    @Modifying
    @Transactional
    @Query(nativeQuery = true, value =
            """
            UPDATE Product
            SET status = ?1
            where category = ?2
            """)
    void updateStatus(String status, String category);
}
