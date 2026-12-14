
package Week3lab;

public class QueryStringMain {

    public static void main(String[] args) {

        QueryString query = new QueryString(
            "name=Alice&age=19&country=UK"
        );

    
        
        System.out.println("Name: " + query.getParameter("name"));
        System.out.println("Age: " + query.getParameter("age"));
        System.out.println("Country: " + query.getParameter("country"));


        System.out.println("Has age: " + query.hasParameter("age"));
        System.out.println("Has email: " + query.hasParameter("email"));


        System.out.println("Name offset: " + query.getParameterOffset("name"));
        System.out.println("Age offset: " + query.getParameterOffset("age"));
        System.out.println("Country offset: " + query.getParameterOffset("country"));

        System.out.println(
            QueryString.decode("Hello%2C+world%21")
        );
    }
}
