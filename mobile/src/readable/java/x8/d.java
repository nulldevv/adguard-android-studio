package x8;

import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.net.URLConnection;
import kotlin.jvm.internal.p;

/** BuiltInsResourceLoader.kt */
public final class d {
    public final InputStream a(String path) {
        p.g(path, "path");
        ClassLoader loader = d.class.getClassLoader();
        if (loader == null) return ClassLoader.getSystemResourceAsStream(path);

        URL resource = loader.getResource(path);
        if (resource == null) return null;
        try {
            URLConnection connection = resource.openConnection();
            connection.setUseCaches(false);
            return connection.getInputStream();
        } catch (IOException failure) {
            return propagate(failure);
        }
    }

    // The Kotlin callback accepts no checked exceptions. Preserve the actual IOException.
    @SuppressWarnings("unchecked")
    private static <T extends Throwable> InputStream propagate(IOException failure) throws T {
        throw (T) failure;
    }
}
