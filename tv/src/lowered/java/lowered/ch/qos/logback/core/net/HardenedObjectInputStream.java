package lowered.ch.qos.logback.core.net;

/** ch.qos.logback.core.net.HardenedObjectInputStream */
public final class HardenedObjectInputStream {
    /** [Ljava/lang/String; */
    public static String[] JAVA_PACKAGES;
    /** Ljava/util/List; */
    public Object whitelistedClassNames;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "java.lang";
        o1 = "java.util";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o0, (api.java.lang.String) o1};
        api.ch.qos.logback.core.net.HardenedObjectInputStream.JAVA_PACKAGES = o0;
        return;
    }

    /** <init>(Ljava/io/InputStream;Ljava/util/List;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.java.io.ObjectInputStream) self).$init(arg1);
        arg1 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) arg1).$init();
        ((api.ch.qos.logback.core.net.HardenedObjectInputStream) self).whitelistedClassNames = arg1;
        ((api.java.util.List) arg1).addAll(arg2);
        return;
    }

    /** <init>(Ljava/io/InputStream;[Ljava/lang/String;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.io.ObjectInputStream) self).$init(arg1);
                    arg1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) arg1).$init();
                    ((api.ch.qos.logback.core.net.HardenedObjectInputStream) self).whitelistedClassNames = arg1;
                    if (arg2 == null) { block = 4; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                case 2:
                    i0 = java.lang.reflect.Array.getLength(arg2);
                    if (iA1 >= i0) { block = 4; continue; }
                case 3:
                    o0 = ((api.ch.qos.logback.core.net.HardenedObjectInputStream) self).whitelistedClassNames;
                    o1 = ((Object[]) arg2)[iA1];
                    ((api.java.util.List) o0).add(o1);
                    iA1 = iA1 + 1;
                    block = 2; continue;
                case 4:
                    return;
            }
        }
    }

    /** isWhitelisted(Ljava/lang/String;)Z */
    public static int isWhitelisted(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                case 1:
                    o2 = api.ch.qos.logback.core.net.HardenedObjectInputStream.JAVA_PACKAGES;
                    i3 = java.lang.reflect.Array.getLength(o2);
                    i4 = 1;
                    if (i1 >= i3) { block = 5; continue; }
                case 2:
                    o2 = ((Object[]) o2)[i1];
                    i2 = ((api.java.lang.String) arg1).startsWith(o2);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    return i4;
                case 4:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 5:
                    o1 = ((api.ch.qos.logback.core.net.HardenedObjectInputStream) self).whitelistedClassNames;
                    o1 = ((api.java.util.List) o1).iterator();
                case 6:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 9; continue; }
                case 7:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    i2 = ((api.java.lang.String) arg1).$equals(o2);
                    if (i2 == 0) { block = 6; continue; }
                case 8:
                    return i4;
                case 9:
                    return i0;
            }
        }
    }

    /** addToWhitelist(Ljava/util/List;)V */
    public static void addToWhitelist(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.net.HardenedObjectInputStream) self).whitelistedClassNames;
        ((api.java.util.List) o0).addAll(arg1);
        return;
    }

    /** resolveClass(Ljava/io/ObjectStreamClass;)Ljava/lang/Class; */
    public static Object resolveClass(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.io.ObjectStreamClass) arg1).getName();
                    i0 = ((api.ch.qos.logback.core.net.HardenedObjectInputStream) self).isWhitelisted(o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.java.io.ObjectInputStream) self).$parent$resolveClass(arg1);
                    return arg1;
                case 2:
                    o0 = api.java.io.InvalidClassException.$allocate();
                    o1 = "Unauthorized deserialization attempt";
                    arg1 = ((api.java.io.ObjectStreamClass) arg1).getName();
                    ((api.java.io.InvalidClassException) o0).$init(o1, arg1);
                    throw (Throwable) o0;
            }
        }
    }
}
