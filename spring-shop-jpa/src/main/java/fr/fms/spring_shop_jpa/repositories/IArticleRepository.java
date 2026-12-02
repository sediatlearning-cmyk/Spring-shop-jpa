package fr.fms.spring_shop_jpa.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import fr.fms.spring_shop_jpa.entities.Article;

public interface IArticleRepository extends JpaRepository<Article, Long> {
    List<Article> findByBrand(String brand);

    List<Article> findByBrandContains(String brand);

    List<Article> findByBrandAndPrice(String brand, double price);

    List<Article> findByCategory_Id(Long id);

    @Query("select A from Article A where A.brand like %:x% and A.price <= :y")
    List<Article> searchArticles(@Param("x") String brand, @Param("y") double price);

    Article findById(long id);

    Article findByName(String name);

    List <Article> findAll();

    List<Article> findByBrandAndDescriptionContaining(String brand, String description);

	void deleteById(Long id);

    List<Article> findByPriceBetween(@Param("min") double min, @Param("max") double max);

    List<Article> findByNameContainingIgnoreCase(@Param("name") String name);

     @Query ("select A from Article A where A.brand = :brand and A.price between :min and :max")
    List<Article> findByBrandAndPriceBetween(@Param("brand") String brand, @Param("min") double min, @Param("max") double max);

    @Query("select A from Article A where A.name like %:keyword% or A.description like %:keyword%")
    List<Article> findByNameContainingOrDescriptionContaining(@Param("keyword") String keyword);
}
