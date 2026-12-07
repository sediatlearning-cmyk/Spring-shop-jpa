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
import fr.fms.spring_shop_jpa.utils.Menu;
import lombok.extern.slf4j.Slf4j;


@Slf4j
@SpringBootApplication
public class SpringShopJpaApplication implements CommandLineRunner {

	private static final String SAMSUNG = "Samsung";
	private static final String HYPHEN = "-------------------------------------------------------";
	private final IArticleRepository articleRepository;
	private final ICategoryRepository categoryRepository;
	private final Menu menu;

	public SpringShopJpaApplication(IArticleRepository articleRepository, ICategoryRepository categoryRepository,
			Menu menu) {
		this.articleRepository = articleRepository;
		this.categoryRepository = categoryRepository;
		this.menu = menu;
	}

	public static void main(String[] args) {
		SpringApplication.run(SpringShopJpaApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {

		String articleNameToFind = "";
		Article article = null;
		String ARTICLE_NAME_MESSAGE = "Please enter the article name: ";
		String CATEGORY_NAME_MESSAGE = "Please enter the category name: ";
		Scanner scanner = new Scanner(System.in);
		int choice = menu.getMenu(scanner);
		double articlePrice;
		do {
			switch (choice) {
				case 1:
					System.out.println(" Affichage sans pagination");

					break;

				case 2:
					System.out.println("Affichage avec pagination");
					break;

				case 3:
					System.out.println("Create a new article");
					System.out.println(HYPHEN);

					log.info(ARTICLE_NAME_MESSAGE);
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
					String articleCategoryName = scanner.nextLine();
					Category articleCategory = categoryRepository.findByName(articleCategoryName);
					if (articleCategory == null) {
						articleCategory = categoryRepository.save(new Category(null, articleCategoryName, null));
					}
					articleRepository
							.save(new Article(null, articleName, articleBrand, articleDescription, articlePrice,
									articleCategory));
					log.info("Article created successfully.");
					break;
				case 4:

					System.out.println("Display an article");
					System.out.println(HYPHEN);
					log.info(ARTICLE_NAME_MESSAGE);
					articleNameToFind = scanner.nextLine();

					article = articleRepository.findByName(articleNameToFind);
					if (article != null) {
						log.info(article.toString());
					} else {
						log.info("Article not found.");
					}
					break;

				case 5:
					System.out.println("Update an article");
					System.out.println(HYPHEN);
					System.out.println("Please enter the article name to update: ");
					articleNameToFind = scanner.nextLine();
					article = articleRepository.findByName(articleNameToFind);
					System.out.println("Which field would you like to change?");
					System.out.println("1. Name");
					System.out.println("2. Brand");
					System.out.println("3. Description");
					System.out.println("4. Price");					
					int fieldChoice = Integer.parseInt(scanner.nextLine());
					
					if (article != null) {
						switch (fieldChoice) {
							case 1:
								System.out.println("Enter the new name: ");
								String newName = scanner.nextLine();
								article.setName(newName);
								break;
							case 2:
								System.out.println("Enter the new brand: ");
								String newBrand = scanner.nextLine();
								article.setBrand(newBrand);
								break;
							case 3:
								System.out.println("Enter the new description: ");
								String newDescription = scanner.nextLine();
								article.setDescription(newDescription);
								break;
							case 4:
								System.out.println("Enter the new price: ");
								double newPrice = Double.parseDouble(scanner.nextLine());
								article.setPrice(newPrice);
								break;
							default:
								log.info("Invalid choice. No changes made.");
						}
					}
					if (article != null) {
					Optional<Article> articleToUpdate = articleRepository.findById(article.getId());
					articleToUpdate.get().setName(article.getName());
					articleToUpdate.get().setBrand(article.getBrand());
					articleToUpdate.get().setDescription(article.getDescription());
					articleToUpdate.get().setPrice(article.getPrice());
					articleRepository.save(articleToUpdate.get());
					log.info("Article updated successfully.");
					} else {
						log.info("Article not found.");
					}
					break;

				case 6:
					System.out.println("Delete an article");
					System.out.println(HYPHEN);
					log.info(ARTICLE_NAME_MESSAGE);
					articleNameToFind = scanner.nextLine();
					article = articleRepository.findByName(articleNameToFind);
					if (article != null) {
						articleRepository.deleteById(article.getId());
						log.info("Article deleted successfully.");
					} else {
						log.info("Article not found.");
					}
					break;

				case 7:
					System.out.println("Create a new category");
					System.out.println(HYPHEN);
					log.info(CATEGORY_NAME_MESSAGE);
					String categoryName = scanner.nextLine();
					categoryRepository.save(new Category(null, categoryName, null));
					log.info("Category created successfully.");
					break;

				case 8:
					System.out.println("Display a category");
					System.out.println(HYPHEN);
					log.info(CATEGORY_NAME_MESSAGE);
					String categoryNameToFind = scanner.nextLine();
					Category category = categoryRepository.findByName(categoryNameToFind);
					if (category != null) {
						log.info(category.toString());
						log.info("Category displayed successfully.");
					} else {
						log.info("Category not found.");
					}
					break;

				case 9:
					System.out.println("Update a category");
					System.out.println(HYPHEN);
					System.out.println("Please enter the category name to update: ");
					String categoryNameToUpdate = scanner.nextLine();
					Category categoryToUpdate = categoryRepository.findByName(categoryNameToUpdate);
					System.out.println("Enter the new name: ");
					String newName = scanner.nextLine();
					if (categoryToUpdate != null) {
					categoryToUpdate.setName(newName);
					}
					categoryRepository.save(categoryToUpdate);
					log.info("Category updated successfully.");
					break;

				case 10:
					System.out.println("Delete a category");
					System.out.println(HYPHEN);
					log.info(CATEGORY_NAME_MESSAGE);
					categoryNameToFind = scanner.nextLine();
					category = categoryRepository.findByName(categoryNameToFind);
					if (category != null) {
						categoryRepository.deleteById(category.getId());
						log.info("Category deleted successfully.");
					} else {
						log.info("Category not found.");
					}
					break;

				case 11:
					System.out.println("Display all articles of a category");
					System.out.println(HYPHEN);
					List<Category> categories = categoryRepository.findAll();
					for ( Category cat : categories) {
						log.info(cat.toString());
					}
					break;

				case 12:
					System.out.println("Exiting the application...");
					break;

				default:
					log.info("Invalid choice. Please try again.");
			}
			choice = menu.getMenu(scanner);
		} while (choice != 12);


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
