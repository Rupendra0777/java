
package Week3lab;

import static org.junit.Assert.assertNull;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

//ctrl shift 0

class QueryStringTest {
	
	private QueryString queryString;
	
	@BeforeEach
	void setUp() {
	    queryString = new QueryString("name=Alice&age=19&country=UK");
	}


    @Test
    void testGetParameter() {

        QueryString querystring = new QueryString(
            "name=Alice&age=19&country=UK"
        );

        assertEquals("Alice", querystring.getParameter("name"));
        assertEquals("19", querystring.getParameter("age"));
        assertEquals("UK", querystring.getParameter("country"));
        assertEquals(null, querystring.getParameter("email"));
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
    @Test
    public void firstParameterOffset() {
        int offset = queryString.getParameterOffset("name");
        assertEquals(0, offset);
    }
    
    @Test
    public void middleParameterOffset() {
        int offset = queryString.getParameterOffset("age");
        assertEquals(11, offset);
    }
    
    @Test
    public void missingParameterOffset() {
        int offset = queryString.getParameterOffset("occupation");
        assertEquals(-1, offset);
    }
    
    @Test
    public void parameterExists() {
        assertTrue(queryString.hasParameter("age"));
    }
    
    @Test
    public void missingParameterDoesNotExist() {
        assertFalse(queryString.hasParameter("occupation"));
    }
    
    @Test
    public void incompleteParameterName() {
        assertFalse(queryString.hasParameter("count"));
    }
    
    @Test
    public void parameterValueIsNotParameterName() {
        assertFalse(queryString.hasParameter("Alice"));
    }
    
    @Test
    public void firstParameterValue() {
        String value = queryString.getParameter("name");
        assertEquals("Alice", value);
    }
    
    @Test
    public void middleParameterValue() {
        String value = queryString.getParameter("age");
        assertEquals("19", value);
    }
    
    @Test
    public void lastParameterValue() {
        String value = queryString.getParameter("country");
        assertEquals("UK", value);
    }
    
    @Test
    public void missingParameterHasNullValue() {
        String value = queryString.getParameter("occupation");
        assertNull(value);
    }
    
    @Test
    public void emptyQueryString() {
        QueryString empty = new QueryString("");
        assertFalse(empty.hasParameter("name"));
        assertNull(empty.getParameter("name"));
    }
    
    @Test
    public void decode() {
        String value = QueryString.decode("Hello%2C+world%21");
        assertEquals("Hello, world!", value);
    }
    
    @Test
    public void decodePlain() {
        String value = QueryString.decode("Alice");
        assertEquals("Alice", value);
    }
    
    @Test
    public void encodedParameterValue() {
        QueryString encoded = new QueryString("message=Hello%2C+world%21");
        String value = encoded.getParameter("message");
        assertEquals("Hello, world!", value);
    }
}
