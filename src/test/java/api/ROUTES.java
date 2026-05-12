package api;

public enum ROUTES {
    BASE_PATH("/v1"),
    API("/api"),
    TOKEN("/token"),
    USERS("/users"),
    PLAYLISTS("/playlists");
public final String value;
    ROUTES(String value) {
        this.value = value;
    }
}
