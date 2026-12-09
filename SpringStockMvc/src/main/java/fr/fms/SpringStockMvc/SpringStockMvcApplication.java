package fr.fms.SpringStockMvc;

import fr.fms.SpringStockMvc.dao.ArticleRepository;
import fr.fms.SpringStockMvc.dao.CategoryRepository;
import fr.fms.SpringStockMvc.entities.Article;
import fr.fms.SpringStockMvc.entities.Category;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@RequiredArgsConstructor
public class SpringStockMvcApplication implements CommandLineRunner {
	private final ArticleRepository articleRepository;
	private final CategoryRepository categoryRepository;

	public static void main(String[] args) {
		SpringApplication.run(SpringStockMvcApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		Category telephone = new Category(null, "Telephone", null);
		categoryRepository.save(telephone);
		articleRepository.save(new Article(null, "Samsung A56", 400, telephone));
		articleRepository.save(new Article(null, "Samsung B56", 500, telephone));
		articleRepository.save(new Article(null, "Samsung C56", 200, telephone));
		articleRepository.save(new Article(null, "Iphone 16", 200, telephone));
		articleRepository.save(new Article(null, "Iphone 17", 500, telephone));
		articleRepository.save(new Article(null, "Iphone 18", 8000, telephone));
		articleRepository.save(new Article(null, "Huawai 63", 5852, telephone));
		articleRepository.save(new Article(null, "Xaomi Large XL", 150, telephone));

		Category ordinateur = new Category(null, "Ordinateur", null);
		categoryRepository.save(ordinateur);
		articleRepository.save(new Article(null, "MSI AB5685", 400, ordinateur));
		articleRepository.save(new Article(null, "MSI B5685", 200, ordinateur));
		articleRepository.save(new Article(null, "MSI C5682", 500, ordinateur));
		articleRepository.save(new Article(null, "MSI D5885", 200, ordinateur));
	}
}
