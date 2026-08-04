package utilities.RequestBuilder;

import io.restassured.filter.Filter;
import io.restassured.filter.FilterContext;
import io.restassured.response.Response;
import io.restassured.specification.FilterableRequestSpecification;
import io.restassured.specification.FilterableResponseSpecification;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Map;

/**
 * RestAssured filter that logs every request as a copy-pasteable cURL command.
 * Enormously helpful when a test fails and you want to reproduce the call by hand.
 */
public class CurlBuilder implements Filter {

    private static final Logger log = LoggerFactory.getLogger(CurlBuilder.class);

    @Override
    public Response filter(FilterableRequestSpecification req,
                           FilterableResponseSpecification res,
                           FilterContext ctx) {
        StringBuilder curl = new StringBuilder("curl -X ").append(req.getMethod()).append(" \\\n");

        for (var header : req.getHeaders()) {
            curl.append("  -H '").append(header.getName()).append(": ").append(header.getValue()).append("' \\\n");
        }

        if (req.getBody() != null) {
            String body = req.getBody().toString().replace("'", "'\\''");
            curl.append("  -d '").append(body).append("' \\\n");
        }

        curl.append("  '").append(req.getURI()).append("'");

        log.info("--- Request ---\n{}", curl);

        Response response = ctx.next(req, res);

        log.info("--- Response [{}] in {}ms ---\n{}",
                response.getStatusCode(),
                response.getTime(),
                truncate(response.getBody().asPrettyString(), 2000));

        return response;
    }

    private static String truncate(String s, int max) {
        if (s == null || s.length() <= max) return s;
        return s.substring(0, max) + "... [truncated " + (s.length() - max) + " chars]";
    }
}
