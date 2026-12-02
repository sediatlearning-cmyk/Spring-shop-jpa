package fr.fms.spring_shop_jpa;

import java.util.*;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import fr.fms.spring_shop_jpa.entities.Article;
import fr.fms.spring_shop_jpa.entities.Category;
import fr.fms.spring_shop_jpa.repositories.IArticleRepository;
import fr.fms.spring_shop_jpa.repositories.ICategoryRepository;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@SpringBootApplication
public class SpringShopJpaApplication implements CommandLineRunner {

	private static final String SAMSUNG = "Samsung";

	private final IArticleRepository articleRepository;
	private final ICategoryRepository categoryRepository;

	public SpringShopJpaApplication(IArticleRepository articleRepository, ICategoryRepository categoryRepository) {
		this.articleRepository = articleRepository;
		this.categoryRepository = categoryRepository;
	}

	public static void main(String[] args) {
		SpringApplication.run(SpringShopJpaApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		/*
		 * Category smartphone = categoryRepository.save(new Category(null,
		 * "Smartphone", null));
		 */
		/*
		 * Category tablet = categoryRepository.save(new Category(null, "Tablette",
		 * null));
		 * Category computer = categoryRepository.save(new Category(null, "computer",
		 * null));
		 */

		/*
		 * articleRepository.save(new Article(null, "S9", SAMSUNG, 250.0, smartphone));
		 * articleRepository.save(new Article(null, "S8", SAMSUNG, 250.0, smartphone));
		 */
		/*
		 * articleRepository.save(new Article(null, "GalaxyS42", SAMSUNG, 1000.0,
		 * smartphone));
		 * articleRepository.save(new Article(null, "Iphone 28,5 Perfect Pro Max Super",
		 * "Apple", 2000.0, smartphone));
		 * articleRepository.save(new Article(null, "SpaceTab", SAMSUNG, 100.0,
		 * tablet));
		 * articleRepository.save(new Article(null, "ePad", "Apple", 99.9, tablet));
		 * articleRepository.save(new Article(null, "R510", "Asus", 2000.0, computer));
		 * articleRepository.save(new Article(null, "F2200X", "MSI", 1000.0, computer));
		 */

		/*
		 * for (Article article : articleRepository.findByBrand(SAMSUNG)) {
		 * log.info(article.toString());
		 * }
		 */

		/*
		 * for (Article article : articleRepository.findByBrandAndPrice(SAMSUNG, 100.0))
		 * {
		 * log.info(article.toString());
		 * }
		 */

		/*
		 * for (Article article : articleRepository.searchArticles("sung", 300.0)) {
		 * log.info(article.toString());
		 * }
		 */

		/*
		 * for (Article article : articleRepository.findAll()) {
		 * log.info(article.toString());
		 * }
		 */

		/* log.info(articleRepository.findById(1L).toString()); */

		/* log.info(articleRepository.findByName("GalaxyS42").toString()); */

		// for (Article article :
		// articleRepository.findByBrandAndDescriptionContaining(SAMSUNG, "espace")) {
		// log.info(article.toString());
		// }

		// articleRepository.deleteById(8L);

		// Article articleToUpdate = articleRepository.findById(7L);
		// articleToUpdate.setName("Galaxy S9");
		// articleRepository.save(articleToUpdate);

		// List<Article> articles = articleRepository.findAll();
		// articles.sort((Article a1, Article a2) -> a2.getId().compareTo(a1.getId()));
		// log.info(articles.toString());

		List<Article> articles = articleRepository.findByPriceBetween(0.0, 120.0);
		for (Article article : articles) {
			log.info(article.toString());
		}
	}
}
