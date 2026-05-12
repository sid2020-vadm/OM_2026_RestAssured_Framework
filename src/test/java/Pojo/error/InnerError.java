package Pojo.error;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class InnerError {

	@JsonProperty("message")
	private String message;

	@JsonProperty("status")
	private int status;


}