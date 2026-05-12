package Pojo.error;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class ErrorRoot {

	@JsonProperty("error")
	private InnerError error;


}