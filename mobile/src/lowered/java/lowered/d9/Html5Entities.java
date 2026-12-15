package lowered.d9;

/** Html5Entities.java (d9.b) */
public final class Html5Entities {
    /** Ljava/util/Map; */
    public static Object a;
    /** Ljava/util/regex/Pattern; */
    public static Object b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.d9.Html5Entities.b();
        api.d9.Html5Entities.a = o0;
        o0 = "^&#[Xx]?";
        o0 = api.java.util.regex.Pattern.compile(o0);
        api.d9.Html5Entities.b = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Ljava/lang/String;)Ljava/lang/String; */
    public static Object a(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "\ufffd";
                    o1 = api.d9.Html5Entities.b;
                    o1 = ((api.java.util.regex.Pattern) o1).matcher(arg1);
                    i2 = ((api.java.util.regex.Matcher) o1).find();
                    i3 = 1;
                    if (i2 == 0) { block = 9; continue; }
                case 1:
                    i2 = ((api.java.util.regex.Matcher) o1).end();
                    i4 = 2;
                    if (i2 != i4) { block = 3; continue; }
                case 2:
                    i2 = 10;
                    block = 4; continue;
                case 3:
                    i2 = 16;
                case 4:
                    try {
                        i1 = ((api.java.util.regex.Matcher) o1).end();
                        i4 = ((api.java.lang.String) arg1).length();
                        i4 = i4 - i3;
                        arg1 = ((api.java.lang.String) arg1).substring(i1, i4);
                        iA0 = api.java.lang.Integer.parseInt(arg1, i2);
                        if (iA0 != 0) { block = 6; continue; }
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 5:
                    try {
                        return o0;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 6:
                    try {
                        o1 = api.java.lang.String.$allocate();
                        arg1 = api.java.lang.Character.toChars(iA0);
                        ((api.java.lang.String) o1).$init(arg1);
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    return o1;
                case 8:
                    return o0;
                case 9:
                    i0 = ((api.java.lang.String) arg1).length();
                    i0 = i0 - i3;
                    o0 = ((api.java.lang.String) arg1).substring(i3, i0);
                    o1 = api.d9.Html5Entities.a;
                    o0 = ((api.java.util.Map) o1).get(o0);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    if (o0 == null) { block = 11; continue; }
                case 10:
                    return o0;
                case 11:
                    return arg1;
            }
        }
    }

    /** b()Ljava/util/Map; */
    public static Object b() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o0).$init();
                    o1 = api.d9.Html5Entities.class;
                    o2 = "/org/commonmark/internal/util/entities.properties";
                    o1 = ((api.java.lang.Class) o1).getResourceAsStream(o2);
                    o2 = "UTF-8";
                    o2 = api.java.nio.charset.Charset.forName(o2);
                case 1:
                    try {
                        o3 = api.java.io.BufferedReader.$allocate();
                        o4 = api.java.io.InputStreamReader.$allocate();
                        ((api.java.io.InputStreamReader) o4).$init(o1, o2);
                        ((api.java.io.BufferedReader) o3).$init(o4);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 2:
                    try {
                        o1 = ((api.java.io.BufferedReader) o3).readLine();
                        if (o1 == null) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 3:
                    try {
                        i2 = ((api.java.lang.String) o1).length();
                        if (i2 != 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 4:
                    try {
                        block = 2; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 5:
                    try {
                        o2 = "=";
                        i2 = ((api.java.lang.String) o1).indexOf(o2);
                        i4 = 0;
                        o4 = null;
                        o4 = ((api.java.lang.String) o1).substring(i4, i2);
                        i2 = i2 + 1;
                        o1 = ((api.java.lang.String) o1).substring(i2);
                        ((api.java.util.Map) o0).put(o4, o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    block = 2; continue;
                case 7:
                    o0 = caughtError;
                    block = 11; continue;
                case 8:
                    try {
                        ((api.java.io.BufferedReader) o3).close();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 9:
                    o1 = "NewLine";
                    o2 = "\n";
                    ((api.java.util.Map) o0).put(o1, o2);
                    return o0;
                case 10:
                    o0 = caughtError;
                    block = 18; continue;
                case 11:
                    try {
                        throw (Throwable) o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 12:
                    o1 = caughtError;
                case 13:
                    try {
                        ((api.java.io.BufferedReader) o3).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 14:
                    block = 17; continue;
                case 15:
                    o2 = caughtError;
                case 16:
                    try {
                        ((api.java.lang.Throwable) o0).addSuppressed(o2);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 17:
                    try {
                        throw (Throwable) o1;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 18:
                    o1 = api.java.lang.IllegalStateException.$allocate();
                    o2 = "Failed reading data for HTML named character references";
                    ((api.java.lang.IllegalStateException) o1).$init(o2, o0);
                    throw (Throwable) o1;
            }
        }
    }
}
