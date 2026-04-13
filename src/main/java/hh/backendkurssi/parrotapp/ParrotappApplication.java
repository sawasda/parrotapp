package hh.backendkurssi.parrotapp;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import hh.backendkurssi.parrotapp.domain.Parrot;
import hh.backendkurssi.parrotapp.domain.ParrotType;
import hh.backendkurssi.parrotapp.repository.ParrotRepository;
import hh.backendkurssi.parrotapp.repository.TypeRepository;

@SpringBootApplication
public class ParrotappApplication {

	private static final Logger log = LoggerFactory.getLogger(ParrotappApplication.class);

	public static void main(String[] args) {
		SpringApplication.run(ParrotappApplication.class, args);
	}

	@Bean
	public CommandLineRunner createDemoRows(ParrotRepository parrotRepository, TypeRepository typeRepository) {
		return (args) -> {

			log.info("Some parrot types");

			ParrotType macaw = new ParrotType("Macaw");
			ParrotType cockatoo = new ParrotType("Cockatoo");
			ParrotType greyparrot = new ParrotType("Grey parrot");
			ParrotType amazonparrot = new ParrotType("Amazon parrot");
			ParrotType cockatiel = new ParrotType("Cockatiel");
			ParrotType lovebird = new ParrotType("Lovebird");

			typeRepository.save(macaw);
			typeRepository.save(cockatoo);
			typeRepository.save(greyparrot);
			typeRepository.save(amazonparrot);
			typeRepository.save(cockatiel);
			typeRepository.save(lovebird);

			log.info("Some parrots");

			parrotRepository.save(new Parrot("Coco", 10, cockatoo));
			parrotRepository.save(new Parrot("Rio", 4, macaw));

			log.info("Fetch all parrot types");

			for(ParrotType type : typeRepository.findAll()) {
				log.info(type.toString());
			}

			log.info("Fetch all parrots");

			for (Parrot parrot : parrotRepository.findAll()) {
				log.info(parrot.toString());
			}
		};
	}
}
