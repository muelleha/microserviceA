package sionic;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class MicroserviceApplicationA {

	public static void main(String[] args)
	{
		System.out.println("Hallo Welt! Die Klasse "+ MicroserviceApplicationA.class.getSimpleName()+ "läuft.");
		SpringApplication.run(MicroserviceApplicationA.class, args);
	}

	// Der neue Add-Endpoint

	@GetMapping("/")
	public String dummy() { return this.getClass().getSimpleName(); }

	// Der neue Add-Endpoint
	@GetMapping("/healthCheck")
	public String healthCheck() { return "I'm alive"; }


	@GetMapping("/add")
	public int add(@RequestParam("zahl1") int zahl1, @RequestParam("zahl2") int zahl2)
	{
		return zahl1 + zahl2;
	}
}
