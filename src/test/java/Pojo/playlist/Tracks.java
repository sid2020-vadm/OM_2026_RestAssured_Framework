package Pojo.playlist;

import java.util.List;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class Tracks{

	@JsonProperty("next")
	private Object next;

	@JsonProperty("total")
	private int total;

	@JsonProperty("offset")
	private int offset;

	@JsonProperty("previous")
	private Object previous;

	@JsonProperty("limit")
	private int limit;

	@JsonProperty("href")
	private String href;

	@JsonProperty("items")
	private List<Object> items;


}