package utilities;

/**
 * Every endpoint path used by any test lives here — one place to update when the API changes.
 * Group by service using nested classes to keep names short at the call site.
 */
public final class Routes {
    private Routes() {}

    public static final class Users {
        private Users() {}
        public static final String LIST = "/api/users";
        public static final String BY_ID = "/api/users/{id}";
        public static final String CREATE = "/api/users";
        public static final String UPDATE = "/api/users/{id}";
        public static final String DELETE = "/api/users/{id}";
    }

    public static final class Auth {
        private Auth() {}
        public static final String LOGIN = "/api/login";
        public static final String REGISTER = "/api/register";
    }
}
