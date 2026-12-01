package fr.fms.spring_shop_jpa.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import fr.fms.spring_shop_jpa.entities.Article;
import fr.fms.spring_shop_jpa.entities.Category;

public interface ICategoryRepository extends JpaRepository<Category, Long> {
    List<Article> findByCategory_Id(Long id);
}
