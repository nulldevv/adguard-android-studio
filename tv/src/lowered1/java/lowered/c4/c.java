package lowered.c4;

/** c4.c */
public final class c {
    /** Lc4/c; */
    public static Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.c4.c.$allocate();
        ((api.c4.c) o0).$init();
        api.c4.c.a = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Ljava/lang/String;Ljava/lang/String;)V */
    public static void a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i1 = 0, i2 = 0, i4 = 0, i6 = 0, i7 = 0, i8 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "mimeType";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    if (arg1 == null) { block = 5; continue; }
                case 1:
                    o0 = ".";
                    i1 = 0;
                    o1 = null;
                    i2 = 2;
                    o0 = api.V7.o.U0(arg1, o0, o1, i2, o1);
                    i7 = 4;
                    i8 = 0;
                    o8 = null;
                    o3 = "^{}( \\(\\d+\\))?";
                    o4 = "{}";
                    i6 = 0;
                    o6 = null;
                    o5 = arg2;
                    arg2 = api.V7.o.E(o3, o4, o5, i6, i7, o8);
                    o3 = "(invalid)";
                    i4 = 0;
                    o4 = null;
                    iA1 = api.V7.o.K(arg1, o3, i4, i2, o1);
                    if (iA1 != 0) { block = 4; continue; }
                case 2:
                    arg1 = api.java.util.regex.Pattern.compile(arg2);
                    arg1 = ((api.java.util.regex.Pattern) arg1).matcher(o0);
                    iA1 = ((api.java.util.regex.Matcher) arg1).matches();
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    arg1 = api.java.io.IOException.$allocate();
                    arg2 = "Invalid file name or mime-type";
                    ((api.java.io.IOException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 5:
                    arg1 = api.java.io.IOException.$allocate();
                    arg2 = "File name is null";
                    ((api.java.io.IOException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }
}
