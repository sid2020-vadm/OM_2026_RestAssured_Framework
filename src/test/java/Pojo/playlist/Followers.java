package Pojo.playlist;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class Followers{

	@JsonProperty("total")
	private int total;

	@JsonProperty("href")
	private Object href;


}