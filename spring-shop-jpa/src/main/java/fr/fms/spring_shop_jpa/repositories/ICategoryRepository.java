package fr.fms.spring_shop_jpa.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import fr.fms.spring_shop_jpa.entities.Category;

public interface ICategoryRepository extends JpaRepository<Category, Long> {

    Category findByName(String name);
}
