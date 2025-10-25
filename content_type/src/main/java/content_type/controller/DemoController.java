package content_type.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoController {
	@PostMapping(path = "/create",produces= {MediaType.APPLICATION_JSON_VALUE})
		public Employee createEmployee1() {
		Employee e = new Employee();
		e.setName("Jagadeesh");
		e.setId(23);
		return e;
	}
	
	@Value("${name}")
	private String name;

	@GetMapping(path = "/fetch",produces= {MediaType.APPLICATION_XML_VALUE})
	public Employee createEmployee() {
	Employee e = new Employee();
	e.setName(name);
	e.setId(23);
	return e;
}
}
