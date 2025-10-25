package studentManagement.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

@RestControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {
	//You have two options over here if you want you can extend the ResponseEntityExceptionHandler class otherwise you can use the @ExceptionHandler annotation
//    @ExceptionHandler(StudentNotFoundException.class)
	public ResponseEntity<String> studentNotFoundExcepton(StudentNotFoundException exception) {
		String message = exception.getMessage();
		return new ResponseEntity<String>(message, HttpStatus.NOT_FOUND);
	}
}
