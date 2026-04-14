package springboot_Jenkins.Jenkins;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class JController {
 
	@RequestMapping("/test")
	public String getMessage() 
	{
		return "Welcome to Jenkins with Spring Boot!";
	}
	@RequestMapping("/contact")
	public String getContact() 
	{
		return "Contact us at 7223999341";
	
}
	@RequestMapping("/message")
	public String Message()
	{
		return "Welcome Aatish";
	}
}
