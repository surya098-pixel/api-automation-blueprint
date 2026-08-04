package framework.config;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Environment {
    private String name;
    private String baseUrl;
    private String authToken;
}
