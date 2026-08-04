package utilities;

/**
 * Every endpoint path used by any test lives here — one place to update when the API changes.
 * Group by service using nested classes to keep names short at the call site.
 */
public final class Routes {
    private Routes() {}

    public static final class Users {
        private Users() {}
        public static final String LIST = "/users";
        public static final String BY_ID = "/users/{id}";
        public static final String CREATE = "/users";
        public static final String UPDATE = "/users/{id}";
        public static final String DELETE = "/users/{id}";
    }

    public static final class Posts {
        private Posts() {}
        public static final String LIST = "/posts";
        public static final String BY_ID = "/posts/{id}";
    }
}
