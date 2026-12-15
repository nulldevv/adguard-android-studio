package lowered.S6;

/** Annotations.kt (S6.g$a$a) */
public final class Annotations$a$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** T(Lq7/c;)Z */
    public static int T(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = api.S6.Annotations$b$g$b.b(self, arg1);
        return iA1;
    }

    /** a(Lq7/c;)Ljava/lang/Void; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "fqName";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        iA1 = 0;
        arg1 = null;
        return arg1;
    }

    /** f(Lq7/c;)LS6/c; */
    public static Object f(Object self, Object arg1) throws Throwable {
        arg1 = ((api.S6.Annotations$a$a) self).a(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.S6.AnnotationDescriptor.class);
        return arg1;
    }

    /** isEmpty()Z */
    public static int isEmpty(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }

    /** iterator()Ljava/util/Iterator; */
    public static Object iterator(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.n6.q.m();
        o0 = ((api.java.util.List) o0).iterator();
        return o0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        o0 = "EMPTY";
        return o0;
    }
}
