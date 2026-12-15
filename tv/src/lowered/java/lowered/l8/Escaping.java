package lowered.l8;

/** Escaping.java (l8.a) */
public final class Escaping {
    /** Ljava/util/regex/Pattern; */
    public static Object a;
    /** Ljava/util/regex/Pattern; */
    public static Object b;
    /** Ljava/util/regex/Pattern; */
    public static Object c;
    /** [C */
    public static char[] d;
    /** Ljava/util/regex/Pattern; */
    public static Object e;
    /** Ll8/a$c; */
    public static Object f;
    /** Ll8/a$c; */
    public static Object g;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        o0 = "[\\\\&]";
        o0 = api.java.util.regex.Pattern.compile(o0);
        api.l8.Escaping.a = o0;
        o0 = "\\\\[!\"#$%&\'()*+,./:;<=>?@\\[\\\\\\]^_`{|}~-]|&(?:#x[a-f0-9]{1,6}|#[0-9]{1,7}|[a-z][a-z0-9]{1,31});";
        i1 = 2;
        o0 = api.java.util.regex.Pattern.compile(o0, i1);
        api.l8.Escaping.b = o0;
        o0 = "(%[a-fA-F0-9]{0,2}|[^:/?#@!$&\'()*+,;=a-zA-Z0-9\\-._~])";
        o0 = api.java.util.regex.Pattern.compile(o0);
        api.l8.Escaping.c = o0;
        i0 = 16;
        o0 = new char[i0];
        ((char[]) o0)[0] = (char) 48;
        ((char[]) o0)[1] = (char) 49;
        ((char[]) o0)[2] = (char) 50;
        ((char[]) o0)[3] = (char) 51;
        ((char[]) o0)[4] = (char) 52;
        ((char[]) o0)[5] = (char) 53;
        ((char[]) o0)[6] = (char) 54;
        ((char[]) o0)[7] = (char) 55;
        ((char[]) o0)[8] = (char) 56;
        ((char[]) o0)[9] = (char) 57;
        ((char[]) o0)[10] = (char) 65;
        ((char[]) o0)[11] = (char) 66;
        ((char[]) o0)[12] = (char) 67;
        ((char[]) o0)[13] = (char) 68;
        ((char[]) o0)[14] = (char) 69;
        ((char[]) o0)[15] = (char) 70;
        api.l8.Escaping.d = o0;
        o0 = "[ \t\r\n]+";
        o0 = api.java.util.regex.Pattern.compile(o0);
        api.l8.Escaping.e = o0;
        o0 = api.l8.Escaping$a.$allocate();
        ((api.l8.Escaping$a) o0).$init();
        api.l8.Escaping.f = o0;
        o0 = api.l8.Escaping$b.$allocate();
        ((api.l8.Escaping$b) o0).$init();
        api.l8.Escaping.g = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a()[C */
    public static Object a() throws Throwable {
        Object o0 = null;
        o0 = api.l8.Escaping.d;
        return o0;
    }

    /** b(Ljava/lang/String;)Ljava/lang/String; */
    public static Object b(Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = ((api.java.lang.String) arg1).trim();
        o0 = api.java.util.Locale.ROOT;
        arg1 = ((api.java.lang.String) arg1).toLowerCase(o0);
        o0 = api.l8.Escaping.e;
        arg1 = ((api.java.util.regex.Pattern) o0).matcher(arg1);
        o0 = " ";
        arg1 = ((api.java.util.regex.Matcher) arg1).replaceAll(o0);
        return arg1;
    }

    /** c(Ljava/lang/String;)Ljava/lang/String; */
    public static Object c(Object arg1) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = ((api.java.lang.String) arg1).length();
        i1 = 1;
        i0 = i0 - i1;
        arg1 = ((api.java.lang.String) arg1).substring(i1, i0);
        arg1 = api.l8.Escaping.b(arg1);
        return arg1;
    }

    /** d(Ljava/util/regex/Pattern;Ljava/lang/String;Ll8/a$c;)Ljava/lang/String; */
    public static Object d(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.java.util.regex.Pattern) arg1).matcher(arg2);
                    i0 = ((api.java.util.regex.Matcher) arg1).find();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return arg2;
                case 2:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    i1 = ((api.java.lang.String) arg2).length();
                    i1 = i1 + 16;
                    ((api.java.lang.StringBuilder) o0).$init(i1);
                    i1 = 0;
                    o1 = null;
                case 3:
                    i2 = ((api.java.util.regex.Matcher) arg1).start();
                    ((api.java.lang.StringBuilder) o0).append$2(arg2, i1, i2);
                    o1 = ((api.java.util.regex.Matcher) arg1).group();
                    ((api.l8.Escaping$c) arg3).a(o1, o0);
                    i1 = ((api.java.util.regex.Matcher) arg1).end();
                    i2 = ((api.java.util.regex.Matcher) arg1).find();
                    if (i2 != 0) { block = 3; continue; }
                case 4:
                    iA0 = ((api.java.lang.String) arg2).length();
                    if (i1 == iA0) { block = 6; continue; }
                case 5:
                    iA0 = ((api.java.lang.String) arg2).length();
                    ((api.java.lang.StringBuilder) o0).append$2(arg2, i1, iA0);
                case 6:
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    return arg1;
            }
        }
    }

    /** e(Ljava/lang/String;)Ljava/lang/String; */
    public static Object e(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.l8.Escaping.a;
                    o0 = ((api.java.util.regex.Pattern) o0).matcher(arg1);
                    i0 = ((api.java.util.regex.Matcher) o0).find();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.l8.Escaping.b;
                    o1 = api.l8.Escaping.f;
                    arg1 = api.l8.Escaping.d(o0, arg1, o1);
                case 2:
                    return arg1;
            }
        }
    }
}
