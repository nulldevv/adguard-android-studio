package lowered.F7;

/** F7.d */
public final class d {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Ljava/lang/String;)Ljava/io/InputStream; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "path";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = api.F7.d.class;
                    o0 = ((api.java.lang.Class) o0).getClassLoader();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.java.lang.ClassLoader.getSystemResourceAsStream(arg1);
                    return arg1;
                case 2:
                    arg1 = ((api.java.lang.ClassLoader) o0).getResource(arg1);
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 4:
                    arg1 = ((api.java.net.URL) arg1).openConnection();
                    i0 = 0;
                    o0 = null;
                    ((api.java.net.URLConnection) arg1).setUseCaches(i0);
                    arg1 = ((api.java.net.URLConnection) arg1).getInputStream();
                    return arg1;
            }
        }
    }
}
