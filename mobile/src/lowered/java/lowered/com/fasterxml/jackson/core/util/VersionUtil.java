package lowered.com.fasterxml.jackson.core.util;

/** VersionUtil.java (com.fasterxml.jackson.core.util.VersionUtil) */
public final class VersionUtil {
    /** Ljava/util/regex/Pattern; */
    public static Object V_SEP;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = "[-_./;:]";
        o0 = api.java.util.regex.Pattern.compile(o0);
        api.com.fasterxml.jackson.core.util.VersionUtil.V_SEP = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** _close(Ljava/io/Closeable;)V */
    public static void _close(Object arg1) throws Throwable {
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        ((api.java.io.Closeable) arg1).close();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 1; continue;
                    }
                case 1:
                    return;
            }
        }
    }

    /** mavenVersionFor(Ljava/lang/ClassLoader;Ljava/lang/String;Ljava/lang/String;)Lcom/fasterxml/jackson/core/Version; */
    public static Object mavenVersionFor(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "META-INF/maven/";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = "\\.";
                    o2 = "/";
                    arg2 = ((api.java.lang.String) arg2).replaceAll(o1, o2);
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    ((api.java.lang.StringBuilder) o0).append(arg3);
                    arg2 = "/pom.properties";
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o0).$toString();
                    arg1 = ((api.java.lang.ClassLoader) arg1).getResourceAsStream(arg2);
                    if (arg1 == null) { block = 5; continue; }
                case 1:
                    try {
                        arg2 = api.java.util.Properties.$allocate();
                        ((api.java.util.Properties) arg2).$init();
                        ((api.java.util.Properties) arg2).load(arg1);
                        arg3 = "version";
                        arg3 = ((api.java.util.Properties) arg2).getProperty(arg3);
                        o0 = "artifactId";
                        o0 = ((api.java.util.Properties) arg2).getProperty(o0);
                        o1 = "groupId";
                        arg2 = ((api.java.util.Properties) arg2).getProperty(o1);
                        arg2 = api.com.fasterxml.jackson.core.util.VersionUtil.parseVersion(arg3, arg2, o0);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    api.com.fasterxml.jackson.core.util.VersionUtil._close(arg1);
                    return arg2;
                case 3:
                    arg2 = caughtError;
                    api.com.fasterxml.jackson.core.util.VersionUtil._close(arg1);
                    throw (Throwable) arg2;
                case 4:
                    api.com.fasterxml.jackson.core.util.VersionUtil._close(arg1);
                case 5:
                    arg1 = api.com.fasterxml.jackson.core.Version.unknownVersion();
                    return arg1;
            }
        }
    }

    /** packageVersionFor(Ljava/lang/Class;)Lcom/fasterxml/jackson/core/Version; */
    public static Object packageVersionFor(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        o1 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o1).$init();
                        o2 = ((api.java.lang.Class) arg1).getPackage();
                        o2 = ((api.java.lang.Package) o2).getName();
                        ((api.java.lang.StringBuilder) o1).append(o2);
                        o2 = ".PackageVersion";
                        ((api.java.lang.StringBuilder) o1).append(o2);
                        o1 = ((api.java.lang.StringBuilder) o1).$toString();
                        arg1 = ((api.java.lang.Class) arg1).getClassLoader();
                        i2 = 1;
                        arg1 = api.java.lang.Class.forName(o1, i2, arg1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        o1 = ((api.java.lang.Class) arg1).getDeclaredConstructor(o0);
                        o1 = ((api.java.lang.reflect.Constructor) o1).newInstance(o0);
                        o1 = bridge.Runtime.cast(o1, api.com.fasterxml.jackson.core.Versioned.class);
                        o0 = ((api.com.fasterxml.jackson.core.Versioned) o1).version();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    try {
                        o1 = api.java.lang.IllegalArgumentException.$allocate();
                        o2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o2).$init();
                        o3 = "Failed to get Versioned out of ";
                        ((api.java.lang.StringBuilder) o2).append(o3);
                        ((api.java.lang.StringBuilder) o2).append$2(arg1);
                        arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                        ((api.java.lang.IllegalArgumentException) o1).$init(arg1);
                        throw (Throwable) o1;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    if (o0 != null) { block = 7; continue; }
                case 6:
                    o0 = api.com.fasterxml.jackson.core.Version.unknownVersion();
                case 7:
                    return o0;
            }
        }
    }

    /** parseVersion(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/fasterxml/jackson/core/Version; */
    public static Object parseVersion(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 12; continue; }
                case 1:
                    arg1 = ((api.java.lang.String) arg1).trim();
                    i0 = ((api.java.lang.String) arg1).length();
                    if (i0 <= 0) { block = 12; continue; }
                case 2:
                    o0 = api.com.fasterxml.jackson.core.util.VersionUtil.V_SEP;
                    arg1 = ((api.java.util.regex.Pattern) o0).split(arg1);
                    o7 = api.com.fasterxml.jackson.core.Version.$allocate();
                    i0 = 0;
                    o0 = null;
                    o1 = ((Object[]) arg1)[i0];
                    i1 = api.com.fasterxml.jackson.core.util.VersionUtil.parseVersionPart(o1);
                    i2 = java.lang.reflect.Array.getLength(arg1);
                    i3 = 1;
                    if (i2 <= i3) { block = 4; continue; }
                case 3:
                    o2 = ((Object[]) arg1)[i3];
                    i2 = api.com.fasterxml.jackson.core.util.VersionUtil.parseVersionPart(o2);
                    block = 5; continue;
                case 4:
                    i2 = i0;
                case 5:
                    i3 = java.lang.reflect.Array.getLength(arg1);
                    i4 = 2;
                    if (i3 <= i4) { block = 7; continue; }
                case 6:
                    o0 = ((Object[]) arg1)[i4];
                    i0 = api.com.fasterxml.jackson.core.util.VersionUtil.parseVersionPart(o0);
                case 7:
                    i3 = i0;
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i4 = 3;
                    if (i0 <= i4) { block = 10; continue; }
                case 8:
                    arg1 = ((Object[]) arg1)[i4];
                case 9:
                    o4 = arg1;
                    block = 11; continue;
                case 10:
                    iA0 = 0;
                    arg1 = null;
                    block = 9; continue;
                case 11:
                    o0 = o7;
                    o5 = arg2;
                    o6 = arg3;
                    ((api.com.fasterxml.jackson.core.Version) o0).$init(i1, i2, i3, o4, o5, o6);
                    return o7;
                case 12:
                    arg1 = api.com.fasterxml.jackson.core.Version.unknownVersion();
                    return arg1;
            }
        }
    }

    /** parseVersionPart(Ljava/lang/String;)I */
    public static int parseVersionPart(Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) arg1).length();
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    if (i1 >= i0) { block = 6; continue; }
                case 2:
                    i3 = ((api.java.lang.String) arg1).charAt(i1);
                    i4 = 57;
                    if (i3 > i4) { block = 6; continue; }
                case 3:
                    i4 = 48;
                    if (i3 >= i4) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i2 = i2 * 10;
                    i3 = i3 + -48;
                    i2 = i2 + i3;
                    i1 = i1 + 1;
                    block = 1; continue;
                case 6:
                    return i2;
            }
        }
    }

    /** throwInternal()V */
    public static void throwInternal() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.RuntimeException.$allocate();
        o1 = "Internal error: this code path should never get executed";
        ((api.java.lang.RuntimeException) o0).$init(o1);
        throw (Throwable) o0;
    }

    /** versionFor(Ljava/lang/Class;)Lcom/fasterxml/jackson/core/Version; */
    public static Object versionFor(Object arg1) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.com.fasterxml.jackson.core.util.VersionUtil.packageVersionFor(arg1);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.com.fasterxml.jackson.core.Version.unknownVersion();
                case 2:
                    return arg1;
            }
        }
    }

    /** version()Lcom/fasterxml/jackson/core/Version; */
    public static Object version(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.Version.unknownVersion();
        return o0;
    }
}
