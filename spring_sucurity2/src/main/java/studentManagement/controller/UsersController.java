package studentManagement.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import studentManagement.model.Users;
import studentManagement.service.UserService;

@RestController
public class UsersController {
	@Autowired
	private UserService userService;
	
	@PostMapping("/register")
	public Users register(@RequestBody Users user) {
		return userService.register(user);
	}
	
//	@PostMapping("/loginUser")
//	public String login(@RequestBody Users user) {
//		System.out.println(user);
//		return userService.verify(user);
//	}
	
	@PostMapping("/loginUser")
	public ResponseEntity<String> login(@RequestBody Users user, HttpServletResponse response) {
	    String jwt = userService.verify(user); // this should return JWT string
	    System.out.println(jwt);

	    if (jwt == null) {
	        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid credentials");
	    }

	    // Store JWT in HTTP-only cookie
	    Cookie cookie = new Cookie("jwt", jwt);
	    cookie.setHttpOnly(true);
	    cookie.setSecure(false); // true in production if HTTPS
	    cookie.setPath("/");
	    response.addCookie(cookie);

	    return ResponseEntity.ok("Login successful");
	}
	
	
	@GetMapping("/greet")
	public String greet() {
		return "Hello.........";
	}
}
