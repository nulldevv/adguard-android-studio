package lowered.i8;

/** i8.g */
public final class g {
    /** Li8/g; */
    public static Object a;
    /** LN8/k; */
    public static Object b;
    public static String c;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.i8.g.$allocate();
        ((api.i8.g) o0).$init();
        api.i8.g.a = o0;
        o0 = api.N8.k.$allocate();
        o1 = "[^\\p{L}\\p{Digit}]";
        ((api.N8.k) o0).$init(o1);
        api.i8.g.b = o0;
        o0 = "$context_receiver";
        api.i8.g.c = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(I)Li8/f; */
    public static Object a(int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA0 = null;
        int i1 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = api.i8.g.c;
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = 95;
        ((api.java.lang.StringBuilder) o0).append$3(i1);
        ((api.java.lang.StringBuilder) o0).append(arg1);
        oA0 = ((api.java.lang.StringBuilder) o0).$toString();
        oA0 = api.i8.f.j(oA0);
        o0 = "identifier(...)";
        api.kotlin.jvm.internal.p.f(oA0, o0);
        return oA0;
    }

    /** b(Ljava/lang/String;)Ljava/lang/String; */
    public static Object b(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "name";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.i8.g.b;
        o1 = "_";
        arg1 = ((api.N8.k) o0).f(arg1, o1);
        return arg1;
    }
}
