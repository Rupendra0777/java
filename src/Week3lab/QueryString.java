
package Week3lab;

import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;

class QueryString {

    String data;

    // Constructor
     QueryString(String data) {
        this.data = data;
    }

    // 1. Get the value of a parameter
    String getParameter(String name) {

        String[] parameters = data.split("&");

        for (String parameter : parameters) {

            String[] parts = parameter.split("=", 2);

            if (parts.length == 2 && parts[0].equals(name)) {
                return decode(parts[1]);
            }
        }

        return null;
    }

    // 2. Check whether a parameter exists
    boolean hasParameter(String name) {

        String[] parameters = data.split("&");

        for (String parameter : parameters) {

            String[] parts = parameter.split("=", 2);

            if (parts[0].equals(name)) {
                return true;
            }
        }

        return false;
    }

    // 3. Get the starting position of a parameter
    int getParameterOffset(String name) {

        int offset = 0;

        String[] parameters = data.split("&");

        for (String parameter : parameters) {

            String[] parts = parameter.split("=", 2);

            if (parts[0].equals(name)) {
                return offset;
            }

            offset += parameter.length() + 1;
        }

        return -1;
    }

    // 4. Decode URL-encoded text
    static String decode(String s) {

        return URLDecoder.decode(s, StandardCharsets.UTF_8);
    }
}
