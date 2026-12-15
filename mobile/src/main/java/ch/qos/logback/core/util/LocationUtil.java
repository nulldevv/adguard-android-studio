package ch.qos.logback.core.util;

import java.io.FileNotFoundException;
import java.net.MalformedURLException;
import java.net.URL;

public class LocationUtil {
    public static final String CLASSPATH_SCHEME = "classpath:";
    public static final String SCHEME_PATTERN = "^\\p{Alpha}[\\p{Alnum}+.-]*:.*$";

    public static URL urlForResource(String text) throws java.io.FileNotFoundException, java.net.MalformedURLException {
        if (text != null) {
            URL resourceBySelfClassLoader;
            if (!text.matches("^\\p{Alpha}[\\p{Alnum}+.-]*:.*$")) {
                resourceBySelfClassLoader = Loader.getResourceBySelfClassLoader(text);
            } else if (text.startsWith("classpath:")) {
                String text2 = text.substring(10);
                String text3 = text2;
                if (text2.startsWith("/")) {
                    text3 = text2.substring(1);
                }

                if (text3.length() == 0) {
                    throw new MalformedURLException("path is required");
                }

                resourceBySelfClassLoader = Loader.getResourceBySelfClassLoader(text3);
            } else {
                resourceBySelfClassLoader = new URL(text);
            }

            if (resourceBySelfClassLoader != null) {
                return resourceBySelfClassLoader;
            } else {
                throw new FileNotFoundException(text);
            }
        } else {
            throw new NullPointerException("location is required");
        }
    }
}
