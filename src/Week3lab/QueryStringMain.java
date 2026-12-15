
package Week3lab;

public class QueryStringMain {

    public static void main(String[] args) {

        QueryString querystring = new QueryString(
            "name=Alice&age=19&country=UK"
        );

    
        
        System.out.println("Name: " + querystring.getParameter("name"));
        System.out.println("Age: " + querystring.getParameter("age"));
        System.out.println("Country: " + querystring.getParameter("country"));


        System.out.println("Has age: " + querystring.hasParameter("age"));
        System.out.println("Has email: " + querystring.hasParameter("email"));


        System.out.println("Name offset: " + querystring.getParameterOffset("name"));
        System.out.println("Age offset: " + querystring.getParameterOffset("age"));
        System.out.println("Country offset: " + querystring.getParameterOffset("country"));

        System.out.println(
            QueryString.decode("Hello%2C+world%21")
        );
    }
}
