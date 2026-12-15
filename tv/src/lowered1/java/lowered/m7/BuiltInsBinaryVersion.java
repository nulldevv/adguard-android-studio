package lowered.m7;

/** BuiltInsBinaryVersion.kt (m7.a) */
public final class BuiltInsBinaryVersion {
    /** Lm7/a$a; */
    public static Object g;
    /** Lm7/a; */
    public static Object h;
    /** Lm7/a; */
    public static Object i;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        o0 = api.m7.BuiltInsBinaryVersion$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.m7.BuiltInsBinaryVersion$a) o0).$init(o1);
        api.m7.BuiltInsBinaryVersion.g = o0;
        o0 = api.m7.BuiltInsBinaryVersion.$allocate();
        i1 = 7;
        i2 = 1;
        i3 = 0;
        o3 = null;
        o1 = new int[] {i2, i3, i1};
        ((api.m7.BuiltInsBinaryVersion) o0).$init(o1);
        api.m7.BuiltInsBinaryVersion.h = o0;
        o0 = api.m7.BuiltInsBinaryVersion.$allocate();
        o1 = new int[i3];
        ((api.m7.BuiltInsBinaryVersion) o0).$init(o1);
        api.m7.BuiltInsBinaryVersion.i = o0;
        return;
    }

    /** <init>([I)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "numbers";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        i0 = java.lang.reflect.Array.getLength(arg1);
        arg1 = api.java.util.Arrays.copyOf$4(arg1, i0);
        ((api.n7.BinaryVersion) self).$init(arg1);
        return;
    }

    /** h()Z */
    public static int h(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = api.m7.BuiltInsBinaryVersion.h;
        i0 = ((api.n7.BinaryVersion) self).f(o0);
        return i0;
    }
}
