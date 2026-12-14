
package Week3lab;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

//ctrl shift 0

class QueryStringTest {


    @Test
    void testGetParameter() {

        QueryString query = new QueryString(
            "name=Alice&age=19&country=UK"
        );

        assertEquals("Alice", query.getParameter("name"));
        assertEquals("19", query.getParameter("age"));
        assertEquals("UK", query.getParameter("country"));
        assertEquals(null, query.getParameter("email"));
    }


    @Test
    void testHasParameter() {

        QueryString query = new QueryString(
            "name=Alice&age=19&country=UK"
        );

        assertTrue(query.hasParameter("name"));
        assertTrue(query.hasParameter("age"));
        assertFalse(query.hasParameter("email"));
    }

   
    @Test
    void testGetParameterOffset() {

        QueryString query = new QueryString(
            "name=Alice&age=19&country=UK"
        );

        assertEquals(0, query.getParameterOffset("name"));
        assertEquals(11, query.getParameterOffset("age"));
        assertEquals(18, query.getParameterOffset("country"));
        assertEquals(-1, query.getParameterOffset("email"));
    }


    @Test
    void testDecode() {

        assertEquals(
            "Hello, world!",
            QueryString.decode("Hello%2C+world%21")
        );
    }
}
