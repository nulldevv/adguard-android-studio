package lowered.q7;

/** NameUtils.kt (q7.g) */
public final class NameUtils {
    /** Lq7/g; */
    public static Object a;
    /** LV7/k; */
    public static Object b;
    public static String c;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.q7.NameUtils.$allocate();
        ((api.q7.NameUtils) o0).$init();
        api.q7.NameUtils.a = o0;
        o0 = api.V7.Regex$k.$allocate();
        o1 = "[^\\p{L}\\p{Digit}]";
        ((api.V7.Regex$k) o0).$init(o1);
        api.q7.NameUtils.b = o0;
        o0 = "$context_receiver";
        api.q7.NameUtils.c = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(I)Lq7/f; */
    public static Object a(int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA0 = null;
        int i1 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = api.q7.NameUtils.c;
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = 95;
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        ((api.java.lang.StringBuilder) o0).append(arg1);
        oA0 = ((api.java.lang.StringBuilder) o0).$toString();
        oA0 = api.q7.Name.j(oA0);
        o0 = "identifier(...)";
        api.kotlin.jvm.internal.Intrinsics.e(oA0, o0);
        return oA0;
    }

    /** b(Ljava/lang/String;)Ljava/lang/String; */
    public static Object b(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = api.q7.NameUtils.b;
        o1 = "_";
        arg1 = ((api.V7.Regex$k) o0).f(arg1, o1);
        return arg1;
    }
}
