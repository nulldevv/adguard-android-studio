package lowered.ch.qos.logback.core.util;

/** ch.qos.logback.core.util.LocationUtil */
public final class LocationUtil {
    public static final String CLASSPATH_SCHEME = "classpath:";
    public static final String SCHEME_PATTERN = "^\\p{Alpha}[\\p{Alnum}+.-]*:.*$";

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** urlForResource(Ljava/lang/String;)Ljava/net/URL; */
    public static Object urlForResource(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 13; continue; }
                case 1:
                    o0 = "^\\p{Alpha}[\\p{Alnum}+.-]*:.*$";
                    i0 = ((api.java.lang.String) arg1).matches(o0);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    o0 = api.ch.qos.logback.core.util.Loader.getResourceBySelfClassLoader(arg1);
                    block = 10; continue;
                case 3:
                    o0 = "classpath:";
                    i0 = ((api.java.lang.String) arg1).startsWith(o0);
                    if (i0 == 0) { block = 9; continue; }
                case 4:
                    i0 = 10;
                    o0 = ((api.java.lang.String) arg1).substring(i0);
                    o1 = "/";
                    i1 = ((api.java.lang.String) o0).startsWith(o1);
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    i1 = 1;
                    o0 = ((api.java.lang.String) o0).substring(i1);
                case 6:
                    i1 = ((api.java.lang.String) o0).length();
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    o0 = api.ch.qos.logback.core.util.Loader.getResourceBySelfClassLoader(o0);
                    block = 10; continue;
                case 8:
                    arg1 = api.java.net.MalformedURLException.$allocate();
                    o0 = "path is required";
                    ((api.java.net.MalformedURLException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 9:
                    o0 = api.java.net.URL.$allocate();
                    ((api.java.net.URL) o0).$init(arg1);
                case 10:
                    if (o0 == null) { block = 12; continue; }
                case 11:
                    return o0;
                case 12:
                    o0 = api.java.io.FileNotFoundException.$allocate();
                    ((api.java.io.FileNotFoundException) o0).$init(arg1);
                    throw (Throwable) o0;
                case 13:
                    arg1 = api.java.lang.NullPointerException.$allocate();
                    o0 = "location is required";
                    ((api.java.lang.NullPointerException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }
}
