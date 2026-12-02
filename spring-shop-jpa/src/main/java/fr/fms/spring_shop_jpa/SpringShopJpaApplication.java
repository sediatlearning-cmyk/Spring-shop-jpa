package fr.fms.spring_shop_jpa;

import java.text.DecimalFormat;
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

		Scanner scanner = new Scanner(System.in);
		int choice = 0;

		log.info("Welcome to our item management application! ");
		log.info("Really looking forward to the web layer, because...");
		log.info("-------------------------------------------------------");
		log.info("1.Display all articles without pagination");
		log.info("2.Display all articles with pagination");
		log.info("*******************************************************");
		log.info("3.Create a new article");
		log.info("4.Display an article");
		log.info("5.Update an article");
		log.info("6.Delete an article");
		log.info("*******************************************************");
		log.info("7.Create a new category");
		log.info("8.Display a category");
		log.info("9.Update a category");
		log.info("10.Delete a category");
		log.info("11.Display all articles of a category");
		log.info("*******************************************************");
		log.info("12.Exit the application");
		log.info("*******************************************************");

		do {
			log.info("Please enter your choice: ");
			choice = Integer.parseInt(scanner.nextLine());
		} while (choice < 1 || choice > 12);
		double articlePrice;
		switch (choice) {
			case 1:
				log.info("Sans pagination");
				break;
			case 2:
				log.info("Avec pagination");
				break;
			case 3:
				log.info("Create a new article");
				log.info("-------------------------------------------------------");

				log.info("Please enter the article name: ");
				String articleName = scanner.nextLine();

				log.info("Please enter the article brand: ");
				String articleBrand = scanner.nextLine();

				log.info("Please enter the article description: ");
				String articleDescription = scanner.nextLine();

				do {
					log.info("Please enter the article price: (example: 99.99) ");
					articlePrice = Double.parseDouble(scanner.nextLine());
					DecimalFormat df = new DecimalFormat("0.00");
					df.format(articlePrice);
				} while (articlePrice < 0);

				log.info("Please enter the article category: ");
				String articleCategory = scanner.nextLine();

				articleRepository.save(new Article(null, articleName, articleBrand, articleDescription, articlePrice,
						new Category(null, articleCategory, null)));

				break;
			case 4:
				log.info("Display an article");
				break;
			case 5:
				log.info("Update an article");
				break;
			case 6:
				log.info("Delete an article");
				break;
			case 7:
				log.info("Create a new category");
				break;
			case 8:
				log.info("Display a category");
				break;
			case 9:
				log.info("Update a category");
				break;
			case 10:
				log.info("Delete a category");
				break;
			case 11:
				log.info("Display all articles of a category");
				break;
			case 12:
				log.info("Exiting the application...");
				break;
			default:
				log.info("Invalid choice. Please try again.");
		}
		// Creation des catégories et des articles
		// Category smartphone = categoryRepository.save(new Category(null,
		// "Smartphone", null));
		// Category tablet = categoryRepository.save(new Category(null, "Tablette",
		// null));
		// Category computer = categoryRepository.save(new Category(null, "computer",
		// null));

		// articleRepository.save(new Article(null, "S9", SAMSUNG, 250.0, smartphone));
		// articleRepository.save(new Article(null, "S8", SAMSUNG, 250.0, smartphone));
		// articleRepository.save(new Article(null, "GalaxyS42", SAMSUNG, 1000.0,
		// smartphone));
		// articleRepository.save(new Article(null, "Iphone 28,5 Perfect Pro Max Super",
		// "Apple", 2000.0, smartphone));
		// articleRepository.save(new Article(null, "SpaceTab", SAMSUNG, 100.0,
		// tablet));
		// articleRepository.save(new Article(null, "ePad", "Apple", 99.9, tablet));
		// articleRepository.save(new Article(null, "R510", "Asus", 2000.0, computer));
		// articleRepository.save(new Article(null, "F2200X", "MSI", 1000.0, computer));

		// Trouver un article par sa marque
		// for (Article article : articleRepository.findByBrand(SAMSUNG)) {
		// log.info(article.toString());
		// }

		// Trouver un article par sa marque et son prix
		// for (Article article : articleRepository.findByBrandAndPrice(SAMSUNG, 100.0))
		// {
		// log.info(article.toString());
		// }

		// Trouver un article par une partie de sa marque et son prix avec une requête
		// personnalisée
		// for (Article article : articleRepository.searchArticles("sung", 300.0)) {
		// log.info(article.toString());
		// }

		// Trouver tous les articles
		// for (Article article : articleRepository.findAll()) {
		// log.info(article.toString());
		// }

		// Trouver un article par son id
		// log.info(articleRepository.findById(1L).toString());

		// Trouver un article par son nom
		// log.info(articleRepository.findByName("GalaxyS42").toString());

		// Trouver un article par sa marque et une partie de sa description
		// for (Article article :
		// articleRepository.findByBrandAndDescriptionContaining(SAMSUNG, "espace")) {
		// log.info(article.toString());
		// }

		// Supprimer un article par son id
		// articleRepository.deleteById(8L);

		// Modifier un article par son id
		// Article articleToUpdate = articleRepository.findById(7L);
		// articleToUpdate.setName("Galaxy S9");
		// articleRepository.save(articleToUpdate);

		// Trier les articles par leur ID et par ordre décroissant
		// Si mode de tri croissant remplacer a2.getId().compareTo(a1.getId()) par
		// a1.getId().compareTo(a2.getId())
		// List<Article> articles = articleRepository.findAll();
		// articles.sort((Article a1, Article a2) -> a2.getId().compareTo(a1.getId()));
		// log.info(articles.toString());

		// Trouver les articles dont le prix est compris entre 0 et 120
		// List<Article> articles = articleRepository.findByPriceBetween(0.0, 120.0);
		// for (Article article : articles) {
		// log.info(article.toString());
		// }

		// Trouver les articles dont le nom contient "galaxy" (insensible à la casse)
		// List<Article> articles =
		// articleRepository.findByNameContainingIgnoreCase("galaxy");
		// for (Article article : articles) {
		// log.info(article.toString());
		// }

		// Trouver les articles dont la marque est "Samsung" et dont le prix est compris
		// entre 0 et 120
		// List<Article> articles =
		// articleRepository.findByBrandAndPriceBetween(SAMSUNG, 0.0, 120.0);
		// for (Article article : articles) {
		// log.info(article.toString());
		// }

		// Trouver les articles dont le nom ou la description contient "Max"
		// List<Article> articles =
		// articleRepository.findByNameContainingOrDescriptionContaining("Max");
		// for (Article article : articles) {
		// log.info(article.toString());
		// }
	}
}
