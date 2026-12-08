package fr.fms.SpringStockMvc;

import fr.fms.SpringStockMvc.dao.ArticleRepository;
import fr.fms.SpringStockMvc.entities.Article;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@RequiredArgsConstructor
public class SpringStockMvcApplication implements CommandLineRunner {
	private final ArticleRepository articleRepository;
	public static void main(String[] args) {
		SpringApplication.run(SpringStockMvcApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		articleRepository.save(new Article(null, "Samsung A56", 400));
		articleRepository.save(new Article(null, "Samsung B56", 500));
		articleRepository.save(new Article(null, "Samsung C56", 200));
		articleRepository.save(new Article(null, "Iphone 16", 200));
		articleRepository.save(new Article(null, "Iphone 17", 500));
		articleRepository.save(new Article(null, "Iphone 18", 8000));
		articleRepository.save(new Article(null, "Huawai 63", 5852));
		articleRepository.save(new Article(null, "Xaomi Large XL", 150));
	}
}
