package studentManagement.dto;

import lombok.Data;

@Data
public class ResponseStructure<T> {
	T data;
	private String message;
	private int stautusCode;
}
