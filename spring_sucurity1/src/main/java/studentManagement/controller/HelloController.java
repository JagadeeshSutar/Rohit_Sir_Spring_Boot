package studentManagement.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
    @GetMapping("/servlet-concepts/servletConfigTest")
	public String greet() {
		return "Hello.....";
	}
    
    @GetMapping("/")
	public String greetHello() {
		return "Hello.....";
	}
    
    
}
